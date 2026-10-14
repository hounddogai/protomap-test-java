package com.acme.finance.closeops.accrual.manifest;

public record MinimumAccrualManifestAdjuster(double minimum) implements AccrualManifestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
