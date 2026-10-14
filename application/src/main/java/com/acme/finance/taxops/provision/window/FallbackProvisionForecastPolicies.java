package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.numbers.Numbers;

public final class FallbackProvisionForecastPolicies {
    private FallbackProvisionForecastPolicies() {}

    public static String fallbackProvisionForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double fallbackProvisionForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
