package com.acme.finance.spendctl.vendorspend.summary;

public record PercentCappedVendorSpendSummaryAdjuster(double percent) implements CappedVendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedVendorSpendSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
