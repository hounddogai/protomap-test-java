package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateAllocationPolicies {
    private TemplateAllocationPolicies() {}

    public static double templateAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String templateAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
