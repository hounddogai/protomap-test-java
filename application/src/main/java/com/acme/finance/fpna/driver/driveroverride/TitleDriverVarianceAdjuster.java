package com.acme.finance.fpna.driver.driveroverride;

import java.util.Map;

public record TitleDriverVarianceAdjuster(Map<String, Double> factors) implements DriverVarianceAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DriverVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
