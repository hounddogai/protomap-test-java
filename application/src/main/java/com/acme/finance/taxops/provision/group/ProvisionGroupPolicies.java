package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.numbers.Numbers;

public final class ProvisionGroupPolicies {
    private ProvisionGroupPolicies() {}

    /** Names the band a provision group score falls in. */
    public static String classifyProvisionGroup(double score) {
        if (score < 21.3) {
            return "critical";
        }
        if (score < 50.9) {
            return "ok";
        }
        if (score < 83.2) {
            return "minimal";
        }
        return "watch";
    }

    public static String provisionGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
