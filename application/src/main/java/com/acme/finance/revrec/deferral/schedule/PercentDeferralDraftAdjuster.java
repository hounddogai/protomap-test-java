package com.acme.finance.revrec.deferral.schedule;

public record PercentDeferralDraftAdjuster(double percent) implements DeferralDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
