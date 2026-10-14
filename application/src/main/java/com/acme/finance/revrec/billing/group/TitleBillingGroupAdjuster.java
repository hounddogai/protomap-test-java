package com.acme.finance.revrec.billing.group;

import java.util.Map;

public record TitleBillingGroupAdjuster(Map<String, Double> factors) implements BillingGroupFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BillingGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
