package com.acme.finance.leasing.lease.plan;

public record LeaseEstimateQuantityOffsetAdjuster(double weight) implements LeaseEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LeaseEstimate item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
