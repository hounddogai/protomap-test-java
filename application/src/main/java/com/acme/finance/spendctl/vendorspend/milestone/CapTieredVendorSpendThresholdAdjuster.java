package com.acme.finance.spendctl.vendorspend.milestone;

public record CapTieredVendorSpendThresholdAdjuster(double cap) implements TieredVendorSpendThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredVendorSpendThreshold item, double value) {
        return Math.min(value, cap);
    }
}
