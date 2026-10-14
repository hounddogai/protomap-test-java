package com.acme.finance.revrec.deferral.estimate;

import java.util.Map;

public record TitleDeferralEstimateAdjuster(Map<String, Double> factors) implements DeferralEstimateFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DeferralEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
