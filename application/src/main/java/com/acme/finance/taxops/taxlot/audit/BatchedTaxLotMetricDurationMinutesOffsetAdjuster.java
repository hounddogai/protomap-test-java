package com.acme.finance.taxops.taxlot.audit;

public record BatchedTaxLotMetricDurationMinutesOffsetAdjuster(double weight) implements BatchedTaxLotMetricFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(BatchedTaxLotMetric item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
