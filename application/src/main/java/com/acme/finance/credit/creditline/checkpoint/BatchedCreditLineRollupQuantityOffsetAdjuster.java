package com.acme.finance.credit.creditline.checkpoint;

public record BatchedCreditLineRollupQuantityOffsetAdjuster(double weight) implements BatchedCreditLineRollupStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(BatchedCreditLineRollup item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
