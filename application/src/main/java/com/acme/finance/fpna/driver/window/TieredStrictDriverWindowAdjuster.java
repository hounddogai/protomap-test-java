package com.acme.finance.fpna.driver.window;

import java.util.List;

public record TieredStrictDriverWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictDriverWindowFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictDriverWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
