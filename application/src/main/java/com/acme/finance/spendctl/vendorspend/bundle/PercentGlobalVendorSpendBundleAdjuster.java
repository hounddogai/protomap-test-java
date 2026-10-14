package com.acme.finance.spendctl.vendorspend.bundle;

public record PercentGlobalVendorSpendBundleAdjuster(double percent) implements GlobalVendorSpendBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalVendorSpendBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
