package com.acme.finance.fpna.driver.agreement;

import java.util.List;

public record TieredDriverPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DriverPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
