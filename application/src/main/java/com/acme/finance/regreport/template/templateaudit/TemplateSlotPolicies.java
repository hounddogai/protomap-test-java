package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateSlotPolicies {
    private TemplateSlotPolicies() {}

    public static double templateSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String templateSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
