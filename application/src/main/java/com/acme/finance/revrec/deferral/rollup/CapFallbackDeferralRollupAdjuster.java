package com.acme.finance.revrec.deferral.rollup;

public record CapFallbackDeferralRollupAdjuster(double cap) implements FallbackDeferralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackDeferralRollup item, double value) {
        return Math.min(value, cap);
    }
}
