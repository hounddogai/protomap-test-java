package com.acme.finance.revrec.billing.allocation;

import java.util.Map;

public record LabelBillingProfileAdjuster(Map<String, Double> factors) implements BillingProfileModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BillingProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
