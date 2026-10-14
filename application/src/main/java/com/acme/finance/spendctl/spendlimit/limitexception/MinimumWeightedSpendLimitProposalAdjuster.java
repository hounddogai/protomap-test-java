package com.acme.finance.spendctl.spendlimit.limitexception;

public record MinimumWeightedSpendLimitProposalAdjuster(double minimum) implements WeightedSpendLimitProposalModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedSpendLimitProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
