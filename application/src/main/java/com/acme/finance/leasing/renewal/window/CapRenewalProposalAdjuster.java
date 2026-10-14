package com.acme.finance.leasing.renewal.window;

public record CapRenewalProposalAdjuster(double cap) implements RenewalProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalProposal item, double value) {
        return Math.min(value, cap);
    }
}
