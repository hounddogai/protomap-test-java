package com.acme.finance.spendctl.spendlimit.proposal;

public record PercentStrictSpendLimitProposalAdjuster(double percent) implements StrictSpendLimitProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictSpendLimitProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
