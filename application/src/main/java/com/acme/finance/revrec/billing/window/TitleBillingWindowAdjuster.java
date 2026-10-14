package com.acme.finance.revrec.billing.window;

import java.util.Map;

public record TitleBillingWindowAdjuster(Map<String, Double> factors) implements BillingWindowStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BillingWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
