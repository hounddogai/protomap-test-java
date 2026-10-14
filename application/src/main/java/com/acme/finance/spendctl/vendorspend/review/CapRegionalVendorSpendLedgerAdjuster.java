package com.acme.finance.spendctl.vendorspend.review;

public record CapRegionalVendorSpendLedgerAdjuster(double cap) implements RegionalVendorSpendLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalVendorSpendLedger item, double value) {
        return Math.min(value, cap);
    }
}
