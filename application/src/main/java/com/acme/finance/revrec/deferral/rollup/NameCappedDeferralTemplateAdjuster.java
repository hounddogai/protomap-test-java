package com.acme.finance.revrec.deferral.rollup;

import java.util.Map;

public record NameCappedDeferralTemplateAdjuster(Map<String, Double> factors) implements CappedDeferralTemplateStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CappedDeferralTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
