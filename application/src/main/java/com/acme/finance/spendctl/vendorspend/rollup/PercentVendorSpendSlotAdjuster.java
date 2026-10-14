package com.acme.finance.spendctl.vendorspend.rollup;

public record PercentVendorSpendSlotAdjuster(double percent) implements VendorSpendSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
