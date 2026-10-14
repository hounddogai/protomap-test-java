package com.acme.finance.spendctl.spendlimit.limitexception;

public record PercentWeightedSpendLimitProposalAdjuster(double percent) implements WeightedSpendLimitProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedSpendLimitProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
