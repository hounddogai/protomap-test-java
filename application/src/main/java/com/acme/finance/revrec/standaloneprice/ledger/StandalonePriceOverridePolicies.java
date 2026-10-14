package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceOverridePolicies {
    private StandalonePriceOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 61183.0, in order. */
    public static int standalonePriceOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61183.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double standalonePriceOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int standalonePriceOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a standalone price override code in its canonical SPO- form. */
    public static String normalizeStandalonePriceOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPO-")) {
            return clean;
        }
        return String.format("SPO-%s", clean.replace(" ", "-"));
    }
}
