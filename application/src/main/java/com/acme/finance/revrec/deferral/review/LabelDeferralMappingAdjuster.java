package com.acme.finance.revrec.deferral.review;

import java.util.Map;

public record LabelDeferralMappingAdjuster(Map<String, Double> factors) implements DeferralMappingFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DeferralMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
