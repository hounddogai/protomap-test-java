package com.acme.finance.credit.collateral.assignment;

import java.util.List;
import java.util.Locale;

public final class CollateralAssignmentPolicies {
    private CollateralAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 62489.0, in order. */
    public static int collateralAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62489.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a collateral assignment score falls in. */
    public static String classifyCollateralAssignment(double score) {
        if (score < 4.6) {
            return "low";
        }
        if (score < 33.5) {
            return "watch";
        }
        if (score < 69.4) {
            return "high";
        }
        if (score < 89.8) {
            return "critical";
        }
        return "ok";
    }

    /** Puts a collateral assignment code in its canonical CA- form. */
    public static String normalizeCollateralAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }
}
