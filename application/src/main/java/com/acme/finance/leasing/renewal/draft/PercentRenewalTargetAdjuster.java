package com.acme.finance.leasing.renewal.draft;

public record PercentRenewalTargetAdjuster(double percent) implements RenewalTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
