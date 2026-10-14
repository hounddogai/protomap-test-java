package com.acme.finance.credit.creditline.slot;

import java.util.Map;

public record CategoryRollingCreditLineBundleAdjuster(
        Map<String, Double> factors) implements RollingCreditLineBundleAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(RollingCreditLineBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
