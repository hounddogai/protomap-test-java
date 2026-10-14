package com.acme.finance.cashmgmt.forecast.policy;

public record ForecastScoreCeilingOffsetAdjuster(double weight) implements ForecastScoreFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(ForecastScore item, double value) {
        return value + item.getCeiling() * weight;
    }
}
