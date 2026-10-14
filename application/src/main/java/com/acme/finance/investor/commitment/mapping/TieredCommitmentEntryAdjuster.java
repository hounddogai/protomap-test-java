package com.acme.finance.investor.commitment.mapping;

import java.util.List;

public record TieredCommitmentEntryAdjuster(List<Double> bounds, List<Double> rates) implements CommitmentEntryStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
