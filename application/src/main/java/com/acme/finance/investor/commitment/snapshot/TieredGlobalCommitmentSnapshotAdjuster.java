package com.acme.finance.investor.commitment.snapshot;

import java.util.List;

public record TieredGlobalCommitmentSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalCommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalCommitmentSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
