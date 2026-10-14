package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultVendorSpendPlanPolicies {
    private DefaultVendorSpendPlanPolicies() {}

    public static String defaultVendorSpendPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a default vendor spend plan score falls in. */
    public static String classifyDefaultVendorSpendPlan(double score) {
        if (score < 35.5) {
            return "high";
        }
        if (score < 44.7) {
            return "critical";
        }
        return "elevated";
    }
}
