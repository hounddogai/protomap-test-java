package com.acme.finance.fpna.driver.summary;

import java.util.Map;

public record CountryGlobalDriverExceptionAdjuster(
        Map<String, Double> factors) implements GlobalDriverExceptionModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalDriverException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
