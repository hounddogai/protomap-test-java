package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedProvisionWindowPolicies {
    private CappedProvisionWindowPolicies() {}

    /** Names the band a capped provision window score falls in. */
    public static String classifyCappedProvisionWindow(double score) {
        if (score < 23.1) {
            return "high";
        }
        if (score < 37.0) {
            return "elevated";
        }
        if (score < 82.2) {
            return "minimal";
        }
        return "low";
    }

    public static String cappedProvisionWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
