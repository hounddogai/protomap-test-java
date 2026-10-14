package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RollingPerformanceObligationThresholdPolicies {
    private RollingPerformanceObligationThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 92885.0, in order. */
    public static int rollingPerformanceObligationThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92885.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rollingPerformanceObligationThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a rolling performance obligation threshold code in its canonical RPOT- form. */
    public static String normalizeRollingPerformanceObligationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPOT-")) {
            return clean;
        }
        return String.format("RPOT-%s", clean.replace(" ", "-"));
    }

    public static double rollingPerformanceObligationThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.08;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
