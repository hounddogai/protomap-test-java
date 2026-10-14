package com.acme.finance.fpna.driver.window;

import java.util.Map;

public record TitleStrictDriverWindowAdjuster(Map<String, Double> factors) implements StrictDriverWindowFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StrictDriverWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
