package com.acme.finance.investor.commitment.baseline;

import java.util.List;

public record TieredCommitmentBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CommitmentBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
