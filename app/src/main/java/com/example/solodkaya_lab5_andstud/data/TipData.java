package com.example.solodkaya_lab5_andstud.data;

import com.example.solodkaya_lab5_andstud.model.Tip;

import java.util.ArrayList;
import java.util.List;

public class TipData {
    public static List<Tip> getTips() {
        List<Tip> tips = new ArrayList<>();
        tips.add(new Tip("Совет 1", "Описание первого совета"));
        tips.add(new Tip("Совет 2", "Описание второго совета"));
        tips.add(new Tip("Совет 3", "Описание третьего совета"));
        return tips;
    }
}
