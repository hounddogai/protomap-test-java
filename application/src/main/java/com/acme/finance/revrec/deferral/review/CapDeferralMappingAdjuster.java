package com.acme.finance.revrec.deferral.review;

public record CapDeferralMappingAdjuster(double cap) implements DeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralMapping item, double value) {
        return Math.min(value, cap);
    }
}
