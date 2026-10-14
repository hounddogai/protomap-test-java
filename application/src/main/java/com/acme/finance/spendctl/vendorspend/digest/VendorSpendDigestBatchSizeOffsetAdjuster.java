package com.acme.finance.spendctl.vendorspend.digest;

public record VendorSpendDigestBatchSizeOffsetAdjuster(double weight) implements VendorSpendDigestAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(VendorSpendDigest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
