package com.acme.finance.spendctl.vendorspend.milestone;

public record TieredVendorSpendThresholdApprovalLimitOffsetAdjuster(
        double weight) implements TieredVendorSpendThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(TieredVendorSpendThreshold item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
