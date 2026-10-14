package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.numbers.Numbers;

public final class CreditLinePlanPolicies {
    private CreditLinePlanPolicies() {}

    public static double creditLinePlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a credit line plan score falls in. */
    public static String classifyCreditLinePlan(double score) {
        if (score < 23.1) {
            return "high";
        }
        if (score < 62.0) {
            return "elevated";
        }
        if (score < 72.6) {
            return "minimal";
        }
        if (score < 88.6) {
            return "medium";
        }
        return "watch";
    }

    public static int creditLinePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
