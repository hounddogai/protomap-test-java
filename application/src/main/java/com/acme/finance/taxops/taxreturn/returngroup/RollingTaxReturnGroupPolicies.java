package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingTaxReturnGroupPolicies {
    private RollingTaxReturnGroupPolicies() {}

    public static double rollingTaxReturnGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String rollingTaxReturnGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a rolling tax return group score falls in. */
    public static String classifyRollingTaxReturnGroup(double score) {
        if (score < 4.7) {
            return "elevated";
        }
        if (score < 15.6) {
            return "watch";
        }
        if (score < 77.7) {
            return "medium";
        }
        if (score < 80.5) {
            return "critical";
        }
        return "low";
    }
}
