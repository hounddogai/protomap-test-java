package com.acme.finance.investor.commitment.draft;

import java.util.List;

public record TieredCommitmentTierAdjuster(List<Double> bounds, List<Double> rates) implements CommitmentTierFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
