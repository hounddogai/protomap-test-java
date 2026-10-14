package com.acme.finance.spendctl.vendorspend.review;

public record MinimumRegionalVendorSpendLedgerAdjuster(double minimum) implements RegionalVendorSpendLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalVendorSpendLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
