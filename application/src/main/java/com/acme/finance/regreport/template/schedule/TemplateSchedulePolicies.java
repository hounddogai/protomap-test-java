package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateSchedulePolicies {
    private TemplateSchedulePolicies() {}

    public static int templateScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double templateScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
