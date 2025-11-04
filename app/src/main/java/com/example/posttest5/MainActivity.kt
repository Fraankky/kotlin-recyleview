package com.example.posttest5

import android.app.Dialog
import android.os.Bundle
import android.view.Window
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.posttest5.PostAdapter
import com.example.posttest5.Post
import com.example.posttest5.R
import com.example.posttest5.Story
import com.example.posttest5.StoryAdapter
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.floatingactionbutton.FloatingActionButton
class MainActivity : AppCompatActivity() {

    private lateinit var rvStories: RecyclerView
    private lateinit var rvPosts: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val posts = mutableListOf<Post>()
    private val stories = mutableListOf<Story>()
    private var postIdCounter = 6

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        rvStories = findViewById(R.id.rvStories)
        rvPosts = findViewById(R.id.rvPosts)
        fabAdd = findViewById(R.id.fabAdd)

        // Setup Stories RecyclerView
        stories.addAll(getDummyStories())
        storyAdapter = StoryAdapter(stories)
        rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvStories.adapter = storyAdapter

        // Setup Posts RecyclerView
        posts.addAll(getDummyPosts())
        postAdapter = PostAdapter(posts) { post, position ->
            showBottomSheet(post, position)
        }
        rvPosts.layoutManager = LinearLayoutManager(this)
        rvPosts.adapter = postAdapter

        // FAB Click
        fabAdd.setOnClickListener {
            showAddDialog()
        }
    }

    private fun showBottomSheet(post: Post, position: Int) {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_options, null)
        bottomSheetDialog.setContentView(view)

        val layoutEdit = view.findViewById<LinearLayout>(R.id.layoutEdit)
        val layoutDelete = view.findViewById<LinearLayout>(R.id.layoutDelete)

        layoutEdit.setOnClickListener {
            bottomSheetDialog.dismiss()
            showEditDialog(post, position)
        }

        layoutDelete.setOnClickListener {
            bottomSheetDialog.dismiss()
            postAdapter.deletePost(position)
        }

        bottomSheetDialog.show()
    }

    private fun showAddDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_add_post)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val etUsername = dialog.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialog.findViewById<EditText>(R.id.etCaption)
        val ivPreview = dialog.findViewById<ImageView>(R.id.ivPreviewImage)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)

        // Set default image
        ivPreview.setImageResource(R.drawable.post1)

        btnSave.setOnClickListener {
            val username = etUsername.text.toString()
            val caption = etCaption.text.toString()

            if (username.isNotEmpty() && caption.isNotEmpty()) {
                val newPost = Post(
                    id = postIdCounter++,
                    username = username,
                    userAvatar = R.drawable.avatar1,
                    postImage = R.drawable.post1,
                    caption = caption
                )
                posts.add(0, newPost)
                postAdapter.notifyItemInserted(0)
                rvPosts.smoothScrollToPosition(0)
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun showEditDialog(post: Post, position: Int) {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_edit_post)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val etUsername = dialog.findViewById<EditText>(R.id.etEditUsername)
        val etCaption = dialog.findViewById<EditText>(R.id.etEditCaption)
        val ivPreview = dialog.findViewById<ImageView>(R.id.ivEditPreviewImage)
        val btnSave = dialog.findViewById<Button>(R.id.btnEditSave)

        // Set existing data
        etUsername.setText(post.username)
        etCaption.setText(post.caption)
        ivPreview.setImageResource(post.postImage)

        btnSave.setOnClickListener {
            val username = etUsername.text.toString()
            val caption = etCaption.text.toString()

            if (username.isNotEmpty() && caption.isNotEmpty()) {
                val updatedPost = post.copy(
                    username = username,
                    caption = caption
                )
                postAdapter.updatePost(position, updatedPost)
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun getDummyStories(): List<Story> {
        return listOf(
            Story("intan_dwi", R.drawable.avatar1),
            Story("minda_04", R.drawable.avatar2),
            Story("rubi_community", R.drawable.avatar3),
            Story("rizka", R.drawable.avatar4),
            Story("ahmad", R.drawable.avatar5),
            Story("siti_nur", R.drawable.avatar1),
            Story("budi_s", R.drawable.avatar2),
            Story("eka_p", R.drawable.avatar3),
            Story("dina", R.drawable.avatar4),
            Story("fajar", R.drawable.avatar5),
            Story("gita_m", R.drawable.avatar1),
            Story("hendra", R.drawable.avatar2),
            Story("indah", R.drawable.avatar3),
            Story("joko", R.drawable.avatar4),
            Story("kirana", R.drawable.avatar5)
        )
    }
    private fun getDummyPosts(): List<Post> {
        return listOf(
            Post(
                id = 1,
                username = "intan_dwi",
                userAvatar = R.drawable.avatar1,
                postImage = R.drawable.post1,
                caption = "City Break 🏙️"
            ),
            Post(
                id = 2,
                username = "minda_04",
                userAvatar = R.drawable.avatar2,
                postImage = R.drawable.post2,
                caption = "Hari yang menyenangkan! ✨"
            ),
            Post(
                id = 3,
                username = "rubi_community",
                userAvatar = R.drawable.avatar3,
                postImage = R.drawable.post3,
                caption = "beautiful place"
            ),
            Post(
                id = 4,
                username = "Yorsyd",
                userAvatar = R.drawable.avatar4,
                postImage = R.drawable.post4,
                caption = "City Asoy"
            ),
            Post(
                id = 5,
                username = "intan_dwi",
                userAvatar = R.drawable.avatar1,
                postImage = R.drawable.post1,
                caption = "Liburan ke New York"
            )
        )
    }
}