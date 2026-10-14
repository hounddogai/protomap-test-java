package com.acme.finance.spendctl.vendorspend.request;

public record CapVendorSpendRequestAdjuster(double cap) implements VendorSpendRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendRequest item, double value) {
        return Math.min(value, cap);
    }
}
