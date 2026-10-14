package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalCollateralTargetPolicies {
    private RegionalCollateralTargetPolicies() {}

    public static String regionalCollateralTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a regional collateral target code in its canonical RCT- form. */
    public static String normalizeRegionalCollateralTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RCT-")) {
            return clean;
        }
        return String.format("RCT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 68240.0, in order. */
    public static int regionalCollateralTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68240.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double regionalCollateralTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
