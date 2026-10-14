package com.acme.finance.spendctl.vendorspend.rollup;

public record CapPrimaryVendorSpendSlotAdjuster(double cap) implements PrimaryVendorSpendSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryVendorSpendSlot item, double value) {
        return Math.min(value, cap);
    }
}
