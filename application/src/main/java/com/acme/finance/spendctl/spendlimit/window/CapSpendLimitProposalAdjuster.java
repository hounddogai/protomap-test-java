package com.acme.finance.spendctl.spendlimit.window;

public record CapSpendLimitProposalAdjuster(double cap) implements SpendLimitProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitProposal item, double value) {
        return Math.min(value, cap);
    }
}
