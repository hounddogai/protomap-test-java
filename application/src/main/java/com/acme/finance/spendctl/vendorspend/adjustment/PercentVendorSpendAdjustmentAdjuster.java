package com.acme.finance.spendctl.vendorspend.adjustment;

public record PercentVendorSpendAdjustmentAdjuster(double percent) implements VendorSpendAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
