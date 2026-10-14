package com.acme.finance.revrec.deferral.review;

import java.util.Map;

public record NameTieredDeferralRollupAdjuster(Map<String, Double> factors) implements TieredDeferralRollupStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredDeferralRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
