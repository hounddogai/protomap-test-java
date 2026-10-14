package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyFilingThresholdPolicies {
    private LegacyFilingThresholdPolicies() {}

    /** Puts a legacy filing threshold code in its canonical LFT- form. */
    public static String normalizeLegacyFilingThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LFT-")) {
            return clean;
        }
        return String.format("LFT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 96180.0, in order. */
    public static int legacyFilingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96180.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double legacyFilingThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int legacyFilingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
