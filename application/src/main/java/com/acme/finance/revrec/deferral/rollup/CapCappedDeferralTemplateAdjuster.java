package com.acme.finance.revrec.deferral.rollup;

public record CapCappedDeferralTemplateAdjuster(double cap) implements CappedDeferralTemplateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedDeferralTemplate item, double value) {
        return Math.min(value, cap);
    }
}
