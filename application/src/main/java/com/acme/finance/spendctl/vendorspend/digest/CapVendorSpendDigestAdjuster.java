package com.acme.finance.spendctl.vendorspend.digest;

public record CapVendorSpendDigestAdjuster(double cap) implements VendorSpendDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendDigest item, double value) {
        return Math.min(value, cap);
    }
}
