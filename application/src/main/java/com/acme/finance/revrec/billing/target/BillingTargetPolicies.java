package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.numbers.Numbers;

public final class BillingTargetPolicies {
    private BillingTargetPolicies() {}

    public static String billingTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a billing target score falls in. */
    public static String classifyBillingTarget(double score) {
        if (score < 11.7) {
            return "watch";
        }
        if (score < 47.3) {
            return "medium";
        }
        if (score < 57.2) {
            return "elevated";
        }
        if (score < 95.4) {
            return "low";
        }
        return "critical";
    }
}
