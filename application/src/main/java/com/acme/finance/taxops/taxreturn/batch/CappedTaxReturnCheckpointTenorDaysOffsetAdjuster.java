package com.acme.finance.taxops.taxreturn.batch;

public record CappedTaxReturnCheckpointTenorDaysOffsetAdjuster(
        double weight) implements CappedTaxReturnCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(CappedTaxReturnCheckpoint item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
