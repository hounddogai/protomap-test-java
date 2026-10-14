package com.acme.finance.fpna.allocation.bundle;

public record SeasonalAllocationBundleBookingDateOffsetAdjuster(
        double weight) implements SeasonalAllocationBundleFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(SeasonalAllocationBundle item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
