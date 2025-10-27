package com.example.helloworld1


import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(private val posts: List<Post>) : RecyclerView.Adapter<PostAdapter.VH>() {

    inner class VH(val root: android.view.View) : RecyclerView.ViewHolder(root) {
        val tvName: TextView = root.findViewById(R.id.tvName)
        val tvContent: TextView = root.findViewById(R.id.tvContent)
        val rvImages: RecyclerView = root.findViewById(R.id.rvImages)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val post = posts[position]
        holder.tvName.text = post.author
        holder.tvContent.text = post.content

        // 设置内嵌 RecyclerView 为 GridLayoutManager(3)
        val context = holder.root.context
        val spanCount = 3
        val lm = GridLayoutManager(context, spanCount)
        holder.rvImages.layoutManager = lm

        // 适配器：传入图片列表
        val imageAdapter = ImageGridAdapter(post.imageUrls) { clickPos, url ->
            // 图片点击事件 - 这里简化为打印 log，或可以打开大图 Activity/Fragment
            android.util.Log.d("PostAdapter", "click image $clickPos of post $position url=$url")
        }
        holder.rvImages.adapter = imageAdapter

        // 关键：每个 item 的图片区域高度需要根据屏幕宽度与列数设置正方形格子高度
        // 我们在这里动态设置每个 imageView 的高度：通过监听 adapter 的 onBind 来计算每个 child 的高度
        holder.rvImages.post {
            // 计算每一列图片的宽度（父 RecyclerView 的宽度减 padding 再除以列数）
            val totalWidth = holder.rvImages.width
            val spacingPx = 4 * (spanCount + 1) // 大致的间距估计（若你加了 margin/padding，可在布局中精确控制）
            val itemWidth = totalWidth / spanCount - spacingPx
            // 为了让 Glide 显示正方形，我们可以在 ImageGridAdapter 的 onCreateViewHolder 后设置 ImageView 的高度
            // 这里我们不直接操作 ImageView 的 LayoutParams，因为每个 item 的 onCreate 会触发一次，这里仅保证适配器刷新
            holder.rvImages.adapter?.notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int = posts.size
}