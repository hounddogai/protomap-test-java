package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateRulePolicies {
    private TemplateRulePolicies() {}

    public static String templateRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double templateRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
