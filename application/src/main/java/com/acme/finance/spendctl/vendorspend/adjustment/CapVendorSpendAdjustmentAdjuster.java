package com.acme.finance.spendctl.vendorspend.adjustment;

public record CapVendorSpendAdjustmentAdjuster(double cap) implements VendorSpendAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
