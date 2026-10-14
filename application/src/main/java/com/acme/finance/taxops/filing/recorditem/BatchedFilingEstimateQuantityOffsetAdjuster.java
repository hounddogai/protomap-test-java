package com.acme.finance.taxops.filing.recorditem;

public record BatchedFilingEstimateQuantityOffsetAdjuster(double weight) implements BatchedFilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(BatchedFilingEstimate item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
