package com.acme.finance.spendctl.vendorspend.window;

public record PercentVendorSpendWindowAdjuster(double percent) implements VendorSpendWindowFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
