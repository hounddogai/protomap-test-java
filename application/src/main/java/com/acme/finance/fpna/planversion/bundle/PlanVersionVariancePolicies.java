package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PlanVersionVariancePolicies {
    private PlanVersionVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 55166.0, in order. */
    public static int planVersionVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55166.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String planVersionVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a plan version variance code in its canonical PVV- form. */
    public static String normalizePlanVersionVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVV-")) {
            return clean;
        }
        return String.format("PVV-%s", clean.replace(" ", "-"));
    }
}
