package com.acme.finance.revrec.deferral.rollup;

public record CapDeferralMetricAdjuster(double cap) implements DeferralMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralMetric item, double value) {
        return Math.min(value, cap);
    }
}
