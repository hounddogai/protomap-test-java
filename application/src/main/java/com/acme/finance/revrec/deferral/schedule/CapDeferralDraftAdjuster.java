package com.acme.finance.revrec.deferral.schedule;

public record CapDeferralDraftAdjuster(double cap) implements DeferralDraftAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralDraft item, double value) {
        return Math.min(value, cap);
    }
}
