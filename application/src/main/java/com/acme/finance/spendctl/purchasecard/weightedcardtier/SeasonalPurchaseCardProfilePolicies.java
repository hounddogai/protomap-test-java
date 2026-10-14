package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SeasonalPurchaseCardProfilePolicies {
    private SeasonalPurchaseCardProfilePolicies() {}

    public static double seasonalPurchaseCardProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal purchase card profile code in its canonical SPCP- form. */
    public static String normalizeSeasonalPurchaseCardProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCP-")) {
            return clean;
        }
        return String.format("SPCP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 75382.0, in order. */
    public static int seasonalPurchaseCardProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75382.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String seasonalPurchaseCardProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
