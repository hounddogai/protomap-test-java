package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateProposalPolicies {
    private TemplateProposalPolicies() {}

    public static String templateProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double templateProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
