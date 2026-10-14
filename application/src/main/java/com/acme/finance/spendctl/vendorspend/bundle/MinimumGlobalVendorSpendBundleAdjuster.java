package com.acme.finance.spendctl.vendorspend.bundle;

public record MinimumGlobalVendorSpendBundleAdjuster(double minimum) implements GlobalVendorSpendBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalVendorSpendBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
