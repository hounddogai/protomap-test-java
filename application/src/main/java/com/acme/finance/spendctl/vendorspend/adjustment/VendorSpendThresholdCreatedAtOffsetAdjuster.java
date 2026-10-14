package com.acme.finance.spendctl.vendorspend.adjustment;

public record VendorSpendThresholdCreatedAtOffsetAdjuster(double weight) implements VendorSpendThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(VendorSpendThreshold item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
