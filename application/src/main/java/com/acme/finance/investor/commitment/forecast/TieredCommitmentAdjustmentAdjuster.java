package com.acme.finance.investor.commitment.forecast;

import java.util.List;

public record TieredCommitmentAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CommitmentAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
