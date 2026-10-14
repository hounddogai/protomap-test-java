package com.acme.finance.revrec.deferral.overrideitem;

public record CapGlobalDeferralSummaryAdjuster(double cap) implements GlobalDeferralSummaryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalDeferralSummary item, double value) {
        return Math.min(value, cap);
    }
}
