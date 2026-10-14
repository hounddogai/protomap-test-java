package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.numbers.Numbers;

public final class RegionalTemplateDigestPolicies {
    private RegionalTemplateDigestPolicies() {}

    public static double regionalTemplateDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String regionalTemplateDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
