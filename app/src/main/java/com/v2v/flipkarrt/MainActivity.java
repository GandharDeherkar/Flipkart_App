package com.v2v.flipkarrt;

import android.os.Bundle;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    GridView productGrid;
    int[] productImages = {
            R.drawable.product1,
            R.drawable.product2,
            R.drawable.product3,
            R.drawable.product4
    };

    String[] productNames = {
            "Laptop",
            "Smartphone",
            "Shoes",
            "Watch"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        productGrid = findViewById(R.id.productGrid);
        ProductAdapter adapter = new ProductAdapter(this, productNames, productImages);
        productGrid.setAdapter(adapter);
    }
}