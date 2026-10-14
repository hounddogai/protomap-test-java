package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PoolGroupPolicies {
    private PoolGroupPolicies() {}

    public static int poolGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a pool group code in its canonical PG- form. */
    public static String normalizePoolGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PG-")) {
            return clean;
        }
        return String.format("PG-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 57023.0, in order. */
    public static int poolGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57023.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double poolGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
