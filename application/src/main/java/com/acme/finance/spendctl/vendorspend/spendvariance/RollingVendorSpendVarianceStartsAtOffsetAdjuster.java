package com.acme.finance.spendctl.vendorspend.spendvariance;

public record RollingVendorSpendVarianceStartsAtOffsetAdjuster(
        double weight) implements RollingVendorSpendVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(RollingVendorSpendVariance item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
