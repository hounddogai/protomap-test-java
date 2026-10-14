package com.acme.finance.closeops.accrual.manifest;

public record PercentAccrualEntryAdjuster(double percent) implements AccrualEntryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
