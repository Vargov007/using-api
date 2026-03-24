package com.example.api

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.squareup.picasso.Picasso


class MyAdapter(val context: Activity , private val productArraylist : List<Product>):
    RecyclerView.Adapter<MyAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup,viewType: Int): ViewHolder {
        val itemView = LayoutInflater.from(context).inflate(R.layout.itemview , parent , false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder,position: Int) {
        val currentItm  = productArraylist[position]
        holder.title.text = currentItm.title
        //use Picassso for loading images from url
        Picasso.get().load(currentItm.thumbnail).into(holder.img);
        
        // Format to show one digit after the point (e.g., 4.5)
        holder.rate.text = String.format("%.1f", currentItm.rating)
    }

    override fun getItemCount(): Int {
        return productArraylist.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val title : TextView
        val img : ShapeableImageView
        val rate : TextView

        init {
            title = itemView.findViewById(R.id.producttxt)
            img = itemView.findViewById(R.id.productimg)
            rate = itemView.findViewById(R.id.rate)

        }

    }
}