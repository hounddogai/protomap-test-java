package com.acme.finance.revrec.deferral.assignment;

public record CapDeferralDigestAdjuster(double cap) implements DeferralDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralDigest item, double value) {
        return Math.min(value, cap);
    }
}
