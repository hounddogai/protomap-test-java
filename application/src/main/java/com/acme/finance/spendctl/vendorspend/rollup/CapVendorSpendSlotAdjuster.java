package com.acme.finance.spendctl.vendorspend.rollup;

public record CapVendorSpendSlotAdjuster(double cap) implements VendorSpendSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendSlot item, double value) {
        return Math.min(value, cap);
    }
}
