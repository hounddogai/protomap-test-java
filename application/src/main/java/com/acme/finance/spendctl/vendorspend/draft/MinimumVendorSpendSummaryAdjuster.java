package com.acme.finance.spendctl.vendorspend.draft;

public record MinimumVendorSpendSummaryAdjuster(double minimum) implements VendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
