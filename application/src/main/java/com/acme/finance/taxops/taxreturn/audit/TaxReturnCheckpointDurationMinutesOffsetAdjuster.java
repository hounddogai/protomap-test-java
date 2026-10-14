package com.acme.finance.taxops.taxreturn.audit;

public record TaxReturnCheckpointDurationMinutesOffsetAdjuster(double weight) implements TaxReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(TaxReturnCheckpoint item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
