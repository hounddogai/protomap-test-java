package com.acme.finance.investor.nav.proposal;

public record CapLegacyNavProposalAdjuster(double cap) implements LegacyNavProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyNavProposal item, double value) {
        return Math.min(value, cap);
    }
}
