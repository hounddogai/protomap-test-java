package com.acme.finance.regreport.statutoryreturn.returnestimate;

public record RollingStatutoryReturnEstimateBatchSizeOffsetAdjuster(
        double weight) implements RollingStatutoryReturnEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(RollingStatutoryReturnEstimate item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
