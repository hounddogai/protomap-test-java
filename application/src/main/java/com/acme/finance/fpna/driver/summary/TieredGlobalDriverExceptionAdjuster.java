package com.acme.finance.fpna.driver.summary;

import java.util.List;

public record TieredGlobalDriverExceptionAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalDriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalDriverException item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
