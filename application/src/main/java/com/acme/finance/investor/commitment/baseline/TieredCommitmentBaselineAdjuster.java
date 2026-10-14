package com.acme.finance.investor.commitment.baseline;

import java.util.List;

public record TieredCommitmentBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CommitmentBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
