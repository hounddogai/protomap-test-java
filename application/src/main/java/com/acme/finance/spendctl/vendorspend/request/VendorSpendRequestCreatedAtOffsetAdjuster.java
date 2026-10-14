package com.acme.finance.spendctl.vendorspend.request;

public record VendorSpendRequestCreatedAtOffsetAdjuster(double weight) implements VendorSpendRequestStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(VendorSpendRequest item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
