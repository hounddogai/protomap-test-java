package com.acme.finance.revrec.deferral.window;

public record CapDeferralWindowAdjuster(double cap) implements DeferralWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralWindow item, double value) {
        return Math.min(value, cap);
    }
}
