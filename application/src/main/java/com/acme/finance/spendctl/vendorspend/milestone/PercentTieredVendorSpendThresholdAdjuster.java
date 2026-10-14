package com.acme.finance.spendctl.vendorspend.milestone;

public record PercentTieredVendorSpendThresholdAdjuster(double percent) implements TieredVendorSpendThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredVendorSpendThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
