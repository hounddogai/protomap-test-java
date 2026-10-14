package com.acme.finance.leasing.renewal.entry;

public record RenewalForecastRatioOffsetAdjuster(double weight) implements RenewalForecastFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(RenewalForecast item, double value) {
        return value + item.getRatio() * weight;
    }
}
