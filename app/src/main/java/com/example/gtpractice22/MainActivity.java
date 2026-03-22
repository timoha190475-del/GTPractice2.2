package com.example.gtpractice22;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализируем кнопки
        Button btn1 = findViewById(R.id.btn_frag1);
        Button btn2 = findViewById(R.id.btn_frag2);
        Button btn3 = findViewById(R.id.btn_frag3);

        // По умолчанию при запуске загружаем первый фрагмент в динамический контейнер
        if (savedInstanceState == null) {
            setFragment(new FirstFragment());
        }

        // Обработка нажатий
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setFragment(new FirstFragment());
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setFragment(new SecondFragment());
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setFragment(new ThirdFragment());
            }
        });
    }

    private void setFragment(Fragment fragment) {
        // 1. Получаем FragmentManager (стр. 16)
        FragmentManager fragmentManager = getSupportFragmentManager();

        // 2. Создаем транзакцию (стр. 18)
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // 3. Заменяем текущий фрагмент в контейнере на новый (метод replace)
        transaction.replace(R.id.dynamic_container, fragment);

        // 4. Добавляем в стек возврата (BackStack), чтобы кнопка "Назад"
        // возвращала к предыдущему фрагменту, а не закрывала Activity (стр. 18)
        transaction.addToBackStack(null);

        // 5. Применяем изменения (стр. 18)
        transaction.commit();
    }
}