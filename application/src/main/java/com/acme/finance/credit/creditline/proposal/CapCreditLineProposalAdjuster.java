package com.acme.finance.credit.creditline.proposal;

public record CapCreditLineProposalAdjuster(double cap) implements CreditLineProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineProposal item, double value) {
        return Math.min(value, cap);
    }
}
