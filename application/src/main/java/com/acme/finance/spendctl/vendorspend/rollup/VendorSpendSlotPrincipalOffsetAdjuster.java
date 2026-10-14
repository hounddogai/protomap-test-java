package com.acme.finance.spendctl.vendorspend.rollup;

public record VendorSpendSlotPrincipalOffsetAdjuster(double weight) implements VendorSpendSlotModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(VendorSpendSlot item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
