package com.acme.finance.investor.commitment.target;

import java.util.List;

public record TieredSeasonalCommitmentAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalCommitmentAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalCommitmentAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
