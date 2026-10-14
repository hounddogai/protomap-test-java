package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class TieredPerformanceObligationReviewPolicies {
    private TieredPerformanceObligationReviewPolicies() {}

    /** Puts a tiered performance obligation review code in its canonical TPOR- form. */
    public static String normalizeTieredPerformanceObligationReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPOR-")) {
            return clean;
        }
        return String.format("TPOR-%s", clean.replace(" ", "-"));
    }

    public static String tieredPerformanceObligationReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 20147.0, in order. */
    public static int tieredPerformanceObligationReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20147.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
