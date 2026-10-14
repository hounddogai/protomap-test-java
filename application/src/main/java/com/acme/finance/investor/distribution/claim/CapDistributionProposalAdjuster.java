package com.acme.finance.investor.distribution.claim;

public record CapDistributionProposalAdjuster(double cap) implements DistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionProposal item, double value) {
        return Math.min(value, cap);
    }
}
