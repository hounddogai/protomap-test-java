package com.acme.finance.revrec.deferral.tier;

public record CapScheduledDeferralAdjustmentAdjuster(double cap) implements ScheduledDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledDeferralAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
