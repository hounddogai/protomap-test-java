package com.acme.finance.spendctl.vendorspend.summary;

public record MinimumCappedVendorSpendSummaryAdjuster(double minimum) implements CappedVendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedVendorSpendSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
