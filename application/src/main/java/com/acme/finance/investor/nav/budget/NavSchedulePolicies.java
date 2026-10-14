package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavSchedulePolicies {
    private NavSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 96678.0, in order. */
    public static int navScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96678.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double navScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeNavScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a nav schedule code in its canonical NS- form. */
    public static String normalizeNavScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NS-")) {
            return clean;
        }
        return String.format("NS-%s", clean.replace(" ", "-"));
    }
}
