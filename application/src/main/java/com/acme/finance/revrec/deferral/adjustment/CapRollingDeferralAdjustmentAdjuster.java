package com.acme.finance.revrec.deferral.adjustment;

public record CapRollingDeferralAdjustmentAdjuster(double cap) implements RollingDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingDeferralAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
