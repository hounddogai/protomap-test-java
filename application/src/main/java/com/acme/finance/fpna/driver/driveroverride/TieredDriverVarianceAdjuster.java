package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;

public record TieredDriverVarianceAdjuster(List<Double> bounds, List<Double> rates) implements DriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
