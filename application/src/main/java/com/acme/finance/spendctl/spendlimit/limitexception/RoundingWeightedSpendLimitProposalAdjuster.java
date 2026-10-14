package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedSpendLimitProposalAdjuster(double step) implements WeightedSpendLimitProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedSpendLimitProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
