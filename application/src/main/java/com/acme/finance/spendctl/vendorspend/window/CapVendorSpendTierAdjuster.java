package com.acme.finance.spendctl.vendorspend.window;

public record CapVendorSpendTierAdjuster(double cap) implements VendorSpendTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendTier item, double value) {
        return Math.min(value, cap);
    }
}
