package com.acme.finance.revrec.billing.template;

import java.util.Map;

public record NameBillingTemplateAdjuster(Map<String, Double> factors) implements BillingTemplateAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BillingTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
