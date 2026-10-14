package com.acme.finance.taxops.withholding.estimate;

public record CapBatchedWithholdingEstimateAdjuster(double cap) implements BatchedWithholdingEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedWithholdingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
