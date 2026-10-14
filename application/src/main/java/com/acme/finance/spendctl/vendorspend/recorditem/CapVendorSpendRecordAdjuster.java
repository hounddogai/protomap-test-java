package com.acme.finance.spendctl.vendorspend.recorditem;

public record CapVendorSpendRecordAdjuster(double cap) implements VendorSpendRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendRecord item, double value) {
        return Math.min(value, cap);
    }
}
