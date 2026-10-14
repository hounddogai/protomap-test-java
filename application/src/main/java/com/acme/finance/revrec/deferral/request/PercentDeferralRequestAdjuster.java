package com.acme.finance.revrec.deferral.request;

public record PercentDeferralRequestAdjuster(double percent) implements DeferralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
