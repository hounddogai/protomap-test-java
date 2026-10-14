package com.acme.finance.spendctl.policybreach.batch;

public record PolicyBreachBatchExpiresAtOffsetAdjuster(double weight) implements PolicyBreachBatchModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachBatch item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
