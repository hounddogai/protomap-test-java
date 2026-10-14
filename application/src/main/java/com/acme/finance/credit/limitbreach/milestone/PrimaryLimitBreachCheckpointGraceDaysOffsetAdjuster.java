package com.acme.finance.credit.limitbreach.milestone;

public record PrimaryLimitBreachCheckpointGraceDaysOffsetAdjuster(
        double weight) implements PrimaryLimitBreachCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(PrimaryLimitBreachCheckpoint item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
