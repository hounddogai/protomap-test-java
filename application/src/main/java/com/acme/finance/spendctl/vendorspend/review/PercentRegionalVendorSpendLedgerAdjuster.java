package com.acme.finance.spendctl.vendorspend.review;

public record PercentRegionalVendorSpendLedgerAdjuster(double percent) implements RegionalVendorSpendLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalVendorSpendLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
