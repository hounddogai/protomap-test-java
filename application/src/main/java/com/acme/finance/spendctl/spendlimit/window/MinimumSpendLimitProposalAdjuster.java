package com.acme.finance.spendctl.spendlimit.window;

public record MinimumSpendLimitProposalAdjuster(double minimum) implements SpendLimitProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
