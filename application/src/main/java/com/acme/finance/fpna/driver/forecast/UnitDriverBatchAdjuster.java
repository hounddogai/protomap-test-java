package com.acme.finance.fpna.driver.forecast;

import java.util.Map;

public record UnitDriverBatchAdjuster(Map<String, Double> factors) implements DriverBatchStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DriverBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
