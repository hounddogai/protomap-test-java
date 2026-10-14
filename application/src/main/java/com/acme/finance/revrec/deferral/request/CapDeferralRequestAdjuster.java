package com.acme.finance.revrec.deferral.request;

public record CapDeferralRequestAdjuster(double cap) implements DeferralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralRequest item, double value) {
        return Math.min(value, cap);
    }
}
