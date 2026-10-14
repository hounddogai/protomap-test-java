package com.acme.finance.fpna.driver.cycle;

import java.util.Map;

public record CategoryDriverCycleAdjuster(Map<String, Double> factors) implements DriverCycleAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(DriverCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
