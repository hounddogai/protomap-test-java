package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RenewalReviewPolicies {
    private RenewalReviewPolicies() {}

    /** Names the band a renewal review score falls in. */
    public static String classifyRenewalReview(double score) {
        if (score < 20.7) {
            return "high";
        }
        if (score < 36.1) {
            return "low";
        }
        if (score < 43.4) {
            return "critical";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 26464.0, in order. */
    public static int renewalReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26464.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a renewal review code in its canonical RR- form. */
    public static String normalizeRenewalReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RR-")) {
            return clean;
        }
        return String.format("RR-%s", clean.replace(" ", "-"));
    }

    public static double renewalReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
