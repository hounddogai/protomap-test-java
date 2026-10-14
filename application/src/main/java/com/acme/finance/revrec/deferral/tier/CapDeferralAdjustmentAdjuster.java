package com.acme.finance.revrec.deferral.tier;

public record CapDeferralAdjustmentAdjuster(double cap) implements DeferralAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
