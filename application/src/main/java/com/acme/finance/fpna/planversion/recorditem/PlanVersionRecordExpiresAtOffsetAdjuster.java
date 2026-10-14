package com.acme.finance.fpna.planversion.recorditem;

public record PlanVersionRecordExpiresAtOffsetAdjuster(double weight) implements PlanVersionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(PlanVersionRecord item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
