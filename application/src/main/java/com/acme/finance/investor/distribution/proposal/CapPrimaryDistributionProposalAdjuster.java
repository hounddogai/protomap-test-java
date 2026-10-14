package com.acme.finance.investor.distribution.proposal;

public record CapPrimaryDistributionProposalAdjuster(double cap) implements PrimaryDistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryDistributionProposal item, double value) {
        return Math.min(value, cap);
    }
}
