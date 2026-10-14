package com.acme.finance.cashmgmt.sweep.sweepnotice;

public record PrimarySweepForecastLimitOffsetAdjuster(double weight) implements PrimarySweepForecastModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(PrimarySweepForecast item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
