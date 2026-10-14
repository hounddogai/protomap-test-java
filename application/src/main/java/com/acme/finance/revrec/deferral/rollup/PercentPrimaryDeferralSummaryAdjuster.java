package com.acme.finance.revrec.deferral.rollup;

public record PercentPrimaryDeferralSummaryAdjuster(double percent) implements PrimaryDeferralSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryDeferralSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
