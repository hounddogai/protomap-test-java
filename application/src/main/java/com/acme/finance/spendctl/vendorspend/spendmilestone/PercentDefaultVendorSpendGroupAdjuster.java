package com.acme.finance.spendctl.vendorspend.spendmilestone;

public record PercentDefaultVendorSpendGroupAdjuster(double percent) implements DefaultVendorSpendGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultVendorSpendGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
