package com.acme.finance.spendctl.vendorspend.adjustment;

public record PercentVendorSpendThresholdAdjuster(double percent) implements VendorSpendThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
