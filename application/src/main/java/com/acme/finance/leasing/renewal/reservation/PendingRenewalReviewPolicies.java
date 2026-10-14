package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PendingRenewalReviewPolicies {
    private PendingRenewalReviewPolicies() {}

    public static double pendingRenewalReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 76956.0, in order. */
    public static int pendingRenewalReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76956.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a pending renewal review score falls in. */
    public static String classifyPendingRenewalReview(double score) {
        if (score < 16.3) {
            return "low";
        }
        if (score < 57.1) {
            return "high";
        }
        if (score < 95.6) {
            return "medium";
        }
        return "minimal";
    }

    public static String pendingRenewalReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
