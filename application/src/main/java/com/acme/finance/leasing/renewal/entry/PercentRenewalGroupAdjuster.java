package com.acme.finance.leasing.renewal.entry;

public record PercentRenewalGroupAdjuster(double percent) implements RenewalGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
