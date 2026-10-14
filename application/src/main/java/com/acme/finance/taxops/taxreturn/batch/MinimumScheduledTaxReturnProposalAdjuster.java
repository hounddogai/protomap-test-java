package com.acme.finance.taxops.taxreturn.batch;

public record MinimumScheduledTaxReturnProposalAdjuster(double minimum) implements ScheduledTaxReturnProposalFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledTaxReturnProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
