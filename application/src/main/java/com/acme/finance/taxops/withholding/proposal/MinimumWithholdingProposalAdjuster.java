package com.acme.finance.taxops.withholding.proposal;

public record MinimumWithholdingProposalAdjuster(double minimum) implements WithholdingProposalFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
