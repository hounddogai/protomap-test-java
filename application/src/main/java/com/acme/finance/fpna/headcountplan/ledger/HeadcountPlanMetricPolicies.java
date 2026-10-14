package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanMetricPolicies {
    private HeadcountPlanMetricPolicies() {}

    public static int headcountPlanMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a headcount plan metric code in its canonical HPM- form. */
    public static String normalizeHeadcountPlanMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPM-")) {
            return clean;
        }
        return String.format("HPM-%s", clean.replace(" ", "-"));
    }

    public static double headcountPlanMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 33271.0, in order. */
    public static int headcountPlanMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33271.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
