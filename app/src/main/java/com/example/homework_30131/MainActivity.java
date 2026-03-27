package com.example.homework_30131;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.homework_30131.databinding.ActivityMainBinding;
import com.example.homework_30131.model.Circle;
import com.example.homework_30131.model.Employee;
import com.example.homework_30131.model.Rectangle;
import com.example.homework_30131.model.Shape;
import com.example.homework_30131.model.Triangle;

import java.time.LocalDate;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.tvDisplay.setText("");

        binding.tvDisplay.append("\n*********** Assignment 1 ************");

        Shape rectangle = new Rectangle(10, 12);
        binding.tvDisplay.append("\n\n========== Rectangle ==========");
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

        binding.tvDisplay.append("\n\n************ Assignment 2 ************");

        Employee employee1 = new Employee("Hafizur Rahman",
                50000.0, LocalDate.parse("2021-04-01"));

        binding.tvDisplay.append("\n\n============ Employee 1 Details ============");
        binding.tvDisplay.append("\nName: " + employee1.getName());
        binding.tvDisplay.append("\nSalary: " + employee1.getSalary());
        binding.tvDisplay.append("\nHireDate: " + employee1.getHireDate());
        binding.tvDisplay.append("\nService Year: " + employee1.calculateYearsOfService());


        Employee employee2 = new Employee("Ahosanul Kabir",
                70000.0, LocalDate.parse("2015-04-01"));

        binding.tvDisplay.append("\n\n============ Employee 2 Details ============");
        binding.tvDisplay.append("\nName: " + employee2.getName());
        binding.tvDisplay.append("\nSalary: " + employee2.getSalary());
        binding.tvDisplay.append("\nHireDate: " + employee2.getHireDate());
        binding.tvDisplay.append("\nService Year: " + employee2.calculateYearsOfService());

    }
}