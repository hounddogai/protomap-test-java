package com.acme.finance.spendctl.vendorspend.summary;

public record CapCappedVendorSpendSummaryAdjuster(double cap) implements CappedVendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedVendorSpendSummary item, double value) {
        return Math.min(value, cap);
    }
}
