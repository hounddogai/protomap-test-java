package com.acme.finance.investor.commitment.forecast;

public record CommitmentAdjustmentBatchSizeOffsetAdjuster(double weight) implements CommitmentAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(CommitmentAdjustment item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
