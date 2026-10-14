package com.acme.finance.closeops.elimination.notice;

public record EliminationForecastGraceDaysOffsetAdjuster(double weight) implements EliminationForecastFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(EliminationForecast item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
