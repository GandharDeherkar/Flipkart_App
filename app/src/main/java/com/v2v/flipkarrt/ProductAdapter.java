package com.v2v.flipkarrt;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class ProductAdapter extends BaseAdapter {

    private final Activity context;
    private final String[] productNames;
    private final int[] productImages;

    public ProductAdapter(Activity context, String[] productNames, int[] productImages) {
        this.context = context;
        this.productNames = productNames;
        this.productImages = productImages;
    }

    @Override
    public int getCount() {
        return productNames.length;
    }

    @Override
    public Object getItem(int position) {
        return productNames[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        TextView productName;
        ImageView productImage;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            convertView = inflater.inflate(R.layout.grid_item, parent, false);

            holder = new ViewHolder();
            holder.productName = convertView.findViewById(R.id.productName);
            holder.productImage = convertView.findViewById(R.id.productImage);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.productName.setText(productNames[position]);
        holder.productImage.setImageResource(productImages[position]);

        return convertView;
    }
}