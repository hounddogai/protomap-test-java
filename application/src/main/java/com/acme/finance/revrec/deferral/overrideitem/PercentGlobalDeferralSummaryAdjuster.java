package com.acme.finance.revrec.deferral.overrideitem;

public record PercentGlobalDeferralSummaryAdjuster(double percent) implements GlobalDeferralSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalDeferralSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
