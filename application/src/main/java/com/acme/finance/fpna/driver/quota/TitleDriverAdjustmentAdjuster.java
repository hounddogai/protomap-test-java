package com.acme.finance.fpna.driver.quota;

import java.util.Map;

public record TitleDriverAdjustmentAdjuster(Map<String, Double> factors) implements DriverAdjustmentFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DriverAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
