package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class ContractTemplatePolicies {
    private ContractTemplatePolicies() {}

    public static double contractTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String contractTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
