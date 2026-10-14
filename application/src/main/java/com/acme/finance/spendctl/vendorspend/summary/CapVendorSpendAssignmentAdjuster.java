package com.acme.finance.spendctl.vendorspend.summary;

public record CapVendorSpendAssignmentAdjuster(double cap) implements VendorSpendAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendAssignment item, double value) {
        return Math.min(value, cap);
    }
}
