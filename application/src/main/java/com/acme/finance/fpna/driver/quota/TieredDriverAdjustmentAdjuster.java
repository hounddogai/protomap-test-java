package com.acme.finance.fpna.driver.quota;

import java.util.List;

public record TieredDriverAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DriverAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
