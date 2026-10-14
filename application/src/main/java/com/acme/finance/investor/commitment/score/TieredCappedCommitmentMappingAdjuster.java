package com.acme.finance.investor.commitment.score;

import java.util.List;

public record TieredCappedCommitmentMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedCommitmentMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedCommitmentMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
