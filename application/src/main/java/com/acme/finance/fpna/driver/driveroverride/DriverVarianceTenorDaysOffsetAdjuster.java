package com.acme.finance.fpna.driver.driveroverride;

public record DriverVarianceTenorDaysOffsetAdjuster(double weight) implements DriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(DriverVariance item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
