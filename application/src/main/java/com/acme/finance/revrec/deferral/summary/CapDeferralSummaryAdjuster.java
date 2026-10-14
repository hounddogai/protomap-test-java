package com.acme.finance.revrec.deferral.summary;

public record CapDeferralSummaryAdjuster(double cap) implements DeferralSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralSummary item, double value) {
        return Math.min(value, cap);
    }
}
