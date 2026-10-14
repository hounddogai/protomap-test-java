package com.acme.finance.leasing.rightofuse.preference;

import java.util.Map;

public record NameRightOfUseForecastAdjuster(Map<String, Double> factors) implements RightOfUseForecastStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RightOfUseForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
