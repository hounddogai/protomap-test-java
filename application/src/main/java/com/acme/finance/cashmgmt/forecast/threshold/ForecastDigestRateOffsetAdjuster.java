package com.acme.finance.cashmgmt.forecast.threshold;

public record ForecastDigestRateOffsetAdjuster(double weight) implements ForecastDigestAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ForecastDigest item, double value) {
        return value + item.getRate() * weight;
    }
}
