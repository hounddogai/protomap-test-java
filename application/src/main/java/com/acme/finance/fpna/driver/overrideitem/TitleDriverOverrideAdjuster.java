package com.acme.finance.fpna.driver.overrideitem;

import java.util.Map;

public record TitleDriverOverrideAdjuster(Map<String, Double> factors) implements DriverOverrideAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DriverOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
