package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LimitBreachBaselinePolicies {
    private LimitBreachBaselinePolicies() {}

    public static int limitBreachBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 63400.0, in order. */
    public static int limitBreachBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63400.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double limitBreachBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a limit breach baseline code in its canonical LBB- form. */
    public static String normalizeLimitBreachBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBB-")) {
            return clean;
        }
        return String.format("LBB-%s", clean.replace(" ", "-"));
    }
}
