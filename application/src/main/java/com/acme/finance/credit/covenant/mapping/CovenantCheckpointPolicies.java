package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CovenantCheckpointPolicies {
    private CovenantCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 85636.0, in order. */
    public static int covenantCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85636.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double covenantCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String covenantCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a covenant checkpoint code in its canonical CC- form. */
    public static String normalizeCovenantCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CC-")) {
            return clean;
        }
        return String.format("CC-%s", clean.replace(" ", "-"));
    }
}
