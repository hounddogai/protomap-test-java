package com.acme.finance.spendctl.vendorspend.summary;

public record CappedVendorSpendSummaryPrincipalOffsetAdjuster(double weight) implements CappedVendorSpendSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(CappedVendorSpendSummary item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
