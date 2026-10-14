package com.acme.finance.credit.creditline.proposal;

public record MinimumCreditLineProposalAdjuster(double minimum) implements CreditLineProposalAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
