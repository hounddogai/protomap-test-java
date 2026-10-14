package com.acme.finance.credit.covenant.covenantclaim;

import java.util.List;

public record TieredWeightedCovenantClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedCovenantClaimModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedCovenantClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
