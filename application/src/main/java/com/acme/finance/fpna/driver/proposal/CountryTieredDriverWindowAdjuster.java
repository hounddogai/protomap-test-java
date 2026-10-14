package com.acme.finance.fpna.driver.proposal;

import java.util.Map;

public record CountryTieredDriverWindowAdjuster(Map<String, Double> factors) implements TieredDriverWindowStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(TieredDriverWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
