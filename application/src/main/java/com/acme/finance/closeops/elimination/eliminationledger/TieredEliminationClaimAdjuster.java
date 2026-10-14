package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;

public record TieredEliminationClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements EliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(EliminationClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
