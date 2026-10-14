package com.acme.finance.spendctl.spendlimit.proposal;

public record StrictSpendLimitProposalCostOffsetAdjuster(double weight) implements StrictSpendLimitProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(StrictSpendLimitProposal item, double value) {
        return value + item.getCost() * weight;
    }
}
