package com.example.logbook_caculatorapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView tvDisplay;
    private String currentInput = ""; // Chuỗi số đang nhập
    private String operator = "";     // Toán tử (+, -, *, /)
    private double operand1 = 0;      // Số hạng thứ nhất

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        tvDisplay = findViewById(R.id.tvDisplay);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.tvDisplay), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void onNumberClick(View view) {
        Button button = (Button) view;
        currentInput += button.getText().toString();
        tvDisplay.setText(currentInput);
    }
    public void onOperatorClick(View view) {
        // Nếu chuỗi nhập không rỗng, lưu nó là số hạng 1
        if (!currentInput.isEmpty()) {
            operand1 = Double.parseDouble(currentInput);
        }

        Button button = (Button) view;
        operator = button.getText().toString();
        currentInput = ""; // Reset chuỗi nhập để chuẩn bị cho số hạng 2
    }

    // Hàm này được gọi khi bấm nút C (Clear)
    public void onClearClick(View view) {
        currentInput = "";
        operator = "";
        operand1 = 0;
        tvDisplay.setText("0");
    }

    // Hàm này được gọi khi bấm nút =
    public void onEqualsClick(View view) {
        // Kiểm tra valid input: Phải có toán tử và số hạng 2
        if (operator.isEmpty() || currentInput.isEmpty()) {
            return; // Không làm gì nếu chưa đủ thông tin
        }

        double operand2 = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+":
                result = operand1 + operand2;
                break;
            case "-":
                result = operand1 - operand2;
                break;
            case "*":
                result = operand1 * operand2;
                break;
            case "/":
                // --- KIỂM TRA INPUT HỢP LỆ ---
                if (operand2 == 0) {
                    tvDisplay.setText(getString(R.string.error_divide_by_zero)); // Lấy lỗi từ string.xml
                    currentInput = "";
                    operator = "";
                    operand1 = 0;
                    return;
                }
                result = operand1 / operand2;
                break;
        }

        // Hiển thị kết quả và lưu kết quả cho phép tính tiếp theo
        tvDisplay.setText(String.valueOf(result));
        currentInput = String.valueOf(result); // Kết quả trở thành số hạng 1 cho phép tính mới
        operator = ""; // Reset toán tử
    }
}