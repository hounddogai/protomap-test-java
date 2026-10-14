package com.acme.finance.revrec.billing.billingdigest;

import java.util.Map;

public record TitleManualBillingPolicyAdjuster(Map<String, Double> factors) implements ManualBillingPolicyFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualBillingPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
