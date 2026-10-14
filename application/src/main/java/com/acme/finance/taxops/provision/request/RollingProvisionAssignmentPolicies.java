package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingProvisionAssignmentPolicies {
    private RollingProvisionAssignmentPolicies() {}

    public static double rollingProvisionAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String rollingProvisionAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
