package com.acme.finance.credit.limitbreach.bundle;

public record FallbackLimitBreachCheckpointBookingDateOffsetAdjuster(
        double weight) implements FallbackLimitBreachCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(FallbackLimitBreachCheckpoint item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
