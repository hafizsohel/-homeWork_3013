package com.example.homework_30131;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.homework_30131.databinding.ActivityMainBinding;
import com.example.homework_30131.model.Circle;
import com.example.homework_30131.model.Rectangle;
import com.example.homework_30131.model.Shape;
import com.example.homework_30131.model.Triangle;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.tvDisplay.setText("");

        Shape rectangle = new Rectangle(10, 12);
        binding.tvDisplay.append("\n========== Rectangle ==========");
        binding.tvDisplay.append("\nArea: " + rectangle.calculateArea());
        binding.tvDisplay.append("\nPerimeter: " + rectangle.calculatePerimeter());

        Shape circle = new Circle(5);
        binding.tvDisplay.append("\n\n============ Circle ============");
        binding.tvDisplay.append("\nArea: " + circle.calculateArea());
        binding.tvDisplay.append("\nPerimeter: " + circle.calculatePerimeter());

        Shape triangle = new Triangle(7, 8, 6);
        binding.tvDisplay.append("\n\n=========== Triangle ===========");
        binding.tvDisplay.append("\nArea: " + triangle.calculateArea());
        binding.tvDisplay.append("\nPerimeter: " + triangle.calculatePerimeter());

    }
}