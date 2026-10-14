package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyRenewalCyclePolicies {
    private LegacyRenewalCyclePolicies() {}

    /** Puts a legacy renewal cycle code in its canonical LRC- form. */
    public static String normalizeLegacyRenewalCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRC-")) {
            return clean;
        }
        return String.format("LRC-%s", clean.replace(" ", "-"));
    }

    public static double legacyRenewalCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 67791.0, in order. */
    public static int legacyRenewalCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67791.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
