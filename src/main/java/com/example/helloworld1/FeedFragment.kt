package com.example.helloworld1


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager

class FeedFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_feed, container, false)
        val rvPosts = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvPosts)

        val samplePosts = createSamplePosts()
        val adapter = PostAdapter(samplePosts)
        rvPosts.layoutManager = LinearLayoutManager(requireContext())
        rvPosts.adapter = adapter

        return view
    }

    private fun createSamplePosts(): List<Post> {
        // 使用示例网络图片（Unsplash 小图）。真实项目中请用自己的图片源或本地 drawables
        val images1 = listOf(
            "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d?w=800",
            "https://images.unsplash.com/photo-1529626455594-4ff0802cfb7e?w=800",
            "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=800",
            "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d?w=800",
            "https://images.unsplash.com/photo-1529626455594-4ff0802cfb7e?w=800"
        )

        val images2 = listOf(
            "https://images.unsplash.com/photo-1504198453319-5ce911bafcde?w=800",
            "https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=800",
            "https://images.unsplash.com/photo-1492447166138-50c3889fccb1?w=800",
            "https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=800",
            "https://images.unsplash.com/photo-1492447166138-50c3889fccb1?w=800",
            "https://images.unsplash.com/photo-1504198453319-5ce911bafcde?w=800",
            "https://images.unsplash.com/photo-1504198453319-5ce911bafcde?w=800",
            "https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=800",
            "https://images.unsplash.com/photo-1492447166138-50c3889fccb1?w=800"
        )

        val images3 = listOf(
            "https://images.unsplash.com/photo-1547721064-da6cfb341d50?w=800"
        )

        return listOf(
            Post("小明", "今天天气不错，发几张图记录一下。", images1),
            Post("小红", "这是我最近拍的一组照片，9 张晒单。", images2),
            Post("老王", "只发一张图，简单记录。", images3)
        )
    }
}