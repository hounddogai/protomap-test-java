package com.acme.finance.taxops.filing.recorditem;

public record CapBatchedFilingEstimateAdjuster(double cap) implements BatchedFilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedFilingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
