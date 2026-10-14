package com.acme.finance.investor.commitment.recorditem;

import java.util.List;

public record TieredCommitmentProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CommitmentProfileFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
