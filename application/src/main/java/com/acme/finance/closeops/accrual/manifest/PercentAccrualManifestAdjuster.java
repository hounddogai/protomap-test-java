package com.acme.finance.closeops.accrual.manifest;

public record PercentAccrualManifestAdjuster(double percent) implements AccrualManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
