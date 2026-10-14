package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnCyclePolicies {
    private StatutoryReturnCyclePolicies() {}

    /** Puts a statutory return cycle code in its canonical SRC- form. */
    public static String normalizeStatutoryReturnCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRC-")) {
            return clean;
        }
        return String.format("SRC-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStatutoryReturnCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double statutoryReturnCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 22683.0, in order. */
    public static int statutoryReturnCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22683.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
