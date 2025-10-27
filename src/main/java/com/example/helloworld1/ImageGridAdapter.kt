package com.example.helloworld1

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ImageGridAdapter(
    private val imageUrls: List<String>,
    private val onClick: (position: Int, imageUrl: String) -> Unit = { _, _ -> }
) : RecyclerView.Adapter<ImageGridAdapter.VH>() {

    inner class VH(val imageView: ImageView) : RecyclerView.ViewHolder(imageView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.item_image, parent, false)
        val imageView = view.findViewById<ImageView>(R.id.imageView)
        return VH(imageView)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val url = imageUrls[position]
        Glide.with(holder.imageView.context)
            .load(url)
            .centerCrop()
            .into(holder.imageView)

        holder.imageView.setOnClickListener {
            onClick(position, url)
        }
    }

    override fun getItemCount(): Int = imageUrls.size
}