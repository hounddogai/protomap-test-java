package com.acme.finance.closeops.periodclose.forecast;

public record PeriodCloseForecastSequenceOffsetAdjuster(double weight) implements PeriodCloseForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseForecast item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
