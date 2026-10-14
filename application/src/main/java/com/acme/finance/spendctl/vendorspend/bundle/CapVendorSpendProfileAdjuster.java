package com.acme.finance.spendctl.vendorspend.bundle;

public record CapVendorSpendProfileAdjuster(double cap) implements VendorSpendProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendProfile item, double value) {
        return Math.min(value, cap);
    }
}
