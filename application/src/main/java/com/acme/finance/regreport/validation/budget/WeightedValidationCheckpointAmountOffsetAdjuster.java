package com.acme.finance.regreport.validation.budget;

public record WeightedValidationCheckpointAmountOffsetAdjuster(
        double weight) implements WeightedValidationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(WeightedValidationCheckpoint item, double value) {
        return value + item.getAmount() * weight;
    }
}
