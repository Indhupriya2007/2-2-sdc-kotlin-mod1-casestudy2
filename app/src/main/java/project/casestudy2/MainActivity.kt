package project.casestudy2

import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val linkTextView = findViewById<TextView>(R.id.linkText)
        linkTextView.movementMethod = LinkMovementMethod.getInstance()

        val imageView = findViewById<ImageView>(R.id.tajMahalImage)
        val imageUrl = "https://www.travelandleisure.com/thmb/wdUcyBQyQ0wUVs4wLahp0iWgZhc=/1500x0/filters:no_upscale():max_bytes(150000):strip_icc()/taj-mahal-agra-india-TAJ0217-9eab8f20d11d4391901867ed1ce222b8.jpg"

        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.taj_mahal)
            .error(R.drawable.taj_mahal)
            .into(imageView)
    }
}