package com.acme.finance.taxops.withholding.proposal;

public record CapWithholdingProposalAdjuster(double cap) implements WithholdingProposalFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingProposal item, double value) {
        return Math.min(value, cap);
    }
}
