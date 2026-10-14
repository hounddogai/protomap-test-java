package com.acme.finance.spendctl.vendorspend.bundle;

public record PercentVendorSpendProfileAdjuster(double percent) implements VendorSpendProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
