package com.acme.finance.spendctl.vendorspend.review;

public record RegionalVendorSpendLedgerFloorValueOffsetAdjuster(
        double weight) implements RegionalVendorSpendLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RegionalVendorSpendLedger item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
