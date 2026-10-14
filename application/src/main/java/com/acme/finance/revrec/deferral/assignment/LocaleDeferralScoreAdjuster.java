package com.acme.finance.revrec.deferral.assignment;

import java.util.Map;

public record LocaleDeferralScoreAdjuster(Map<String, Double> factors) implements DeferralScoreStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(DeferralScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
