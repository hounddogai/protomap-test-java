package com.acme.finance.leasing.renewal.claim;

public record PercentRenewalEntryAdjuster(double percent) implements RenewalEntryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
