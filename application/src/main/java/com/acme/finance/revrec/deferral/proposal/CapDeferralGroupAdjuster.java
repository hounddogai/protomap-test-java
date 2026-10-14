package com.acme.finance.revrec.deferral.proposal;

public record CapDeferralGroupAdjuster(double cap) implements DeferralGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralGroup item, double value) {
        return Math.min(value, cap);
    }
}
