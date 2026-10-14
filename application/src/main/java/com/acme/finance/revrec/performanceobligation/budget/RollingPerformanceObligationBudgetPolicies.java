package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingPerformanceObligationBudgetPolicies {
    private RollingPerformanceObligationBudgetPolicies() {}

    public static int rollingPerformanceObligationBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double rollingPerformanceObligationBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a rolling performance obligation budget code in its canonical RPOB- form. */
    public static String normalizeRollingPerformanceObligationBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPOB-")) {
            return clean;
        }
        return String.format("RPOB-%s", clean.replace(" ", "-"));
    }
}
