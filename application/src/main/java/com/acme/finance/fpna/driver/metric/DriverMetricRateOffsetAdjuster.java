package com.acme.finance.fpna.driver.metric;

public record DriverMetricRateOffsetAdjuster(double weight) implements DriverMetricFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(DriverMetric item, double value) {
        return value + item.getRate() * weight;
    }
}
