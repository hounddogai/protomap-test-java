package com.acme.finance.revrec.deferral.review;

public record CapTieredDeferralRollupAdjuster(double cap) implements TieredDeferralRollupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredDeferralRollup item, double value) {
        return Math.min(value, cap);
    }
}
