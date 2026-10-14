package com.acme.finance.credit.covenant.covenantclaim;

import java.util.Map;

public record TitleWeightedCovenantClaimAdjuster(Map<String, Double> factors) implements WeightedCovenantClaimModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedCovenantClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
