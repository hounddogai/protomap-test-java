package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.List;

public record TieredWeightedSpendLimitProposalAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedSpendLimitProposalModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedSpendLimitProposal item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
