package com.example.posttest5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

import com.example.posttest5.Post
import com.example.posttest5.R

class PostAdapter(
    private val posts: MutableList<Post>,
    private val onMoreClick: (Post, Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val userAvatar: ImageView = itemView.findViewById(R.id.ivUserAvatar)
        val username: TextView = itemView.findViewById(R.id.tvUsername)
        val postImage: ImageView = itemView.findViewById(R.id.ivPostImage)
        val caption: TextView = itemView.findViewById(R.id.tvCaption)
        val btnMore: ImageButton = itemView.findViewById(R.id.btnMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]

        holder.userAvatar.setImageResource(post.userAvatar)
        holder.username.text = post.username
        holder.postImage.setImageResource(post.postImage)
        holder.caption.text = post.caption

        holder.btnMore.setOnClickListener {
            onMoreClick(post, position)
        }
    }

    override fun getItemCount() = posts.size

    fun updatePost(position: Int, updatedPost: Post) {
        posts[position] = updatedPost
        notifyItemChanged(position)
    }

    fun deletePost(position: Int) {
        posts.removeAt(position)
        notifyItemRemoved(position)
    }
}