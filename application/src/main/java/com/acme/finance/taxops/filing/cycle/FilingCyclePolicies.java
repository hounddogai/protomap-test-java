package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class FilingCyclePolicies {
    private FilingCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 5082.0, in order. */
    public static int filingCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5082.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double filingCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String filingCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a filing cycle code in its canonical FC- form. */
    public static String normalizeFilingCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FC-")) {
            return clean;
        }
        return String.format("FC-%s", clean.replace(" ", "-"));
    }
}
