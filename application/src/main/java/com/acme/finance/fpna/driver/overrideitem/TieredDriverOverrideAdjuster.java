package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;

public record TieredDriverOverrideAdjuster(List<Double> bounds, List<Double> rates) implements DriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
