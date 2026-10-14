package com.acme.finance.fpna.driver.overrideitem;

import java.util.Map;

public record TitleDriverBaselineAdjuster(Map<String, Double> factors) implements DriverBaselineFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DriverBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
