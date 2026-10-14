package com.acme.finance.credit.collateral.forecast;

import java.util.List;
import java.util.Locale;

public final class CollateralExceptionPolicies {
    private CollateralExceptionPolicies() {}

    /** Puts a collateral exception code in its canonical CE- form. */
    public static String normalizeCollateralExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CE-")) {
            return clean;
        }
        return String.format("CE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a collateral exception score falls in. */
    public static String classifyCollateralException(double score) {
        if (score < 35.6) {
            return "ok";
        }
        if (score < 36.4) {
            return "watch";
        }
        if (score < 58.9) {
            return "medium";
        }
        return "minimal";
    }

    public static int collateralExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 53053.0, in order. */
    public static int collateralExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53053.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
