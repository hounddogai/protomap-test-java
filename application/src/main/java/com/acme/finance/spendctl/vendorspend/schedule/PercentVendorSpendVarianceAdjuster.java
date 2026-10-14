package com.acme.finance.spendctl.vendorspend.schedule;

public record PercentVendorSpendVarianceAdjuster(double percent) implements VendorSpendVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
