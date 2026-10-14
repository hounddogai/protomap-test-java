package com.acme.finance.taxops.taxlot.forecast;

public record FallbackTaxLotForecastStartsAtOffsetAdjuster(double weight) implements FallbackTaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(FallbackTaxLotForecast item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
