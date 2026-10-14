package com.acme.finance.revrec.deferral.review;

public record PercentDeferralMappingAdjuster(double percent) implements DeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
