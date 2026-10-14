package com.acme.finance.spendctl.vendorspend.reservation;

public record CapPrimaryVendorSpendRollupAdjuster(double cap) implements PrimaryVendorSpendRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryVendorSpendRollup item, double value) {
        return Math.min(value, cap);
    }
}
