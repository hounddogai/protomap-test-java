package com.acme.finance.spendctl.vendorspend.reservation;

public record PercentGlobalVendorSpendThresholdAdjuster(double percent) implements GlobalVendorSpendThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalVendorSpendThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
