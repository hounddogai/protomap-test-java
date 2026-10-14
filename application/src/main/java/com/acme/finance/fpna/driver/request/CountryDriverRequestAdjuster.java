package com.acme.finance.fpna.driver.request;

import java.util.Map;

public record CountryDriverRequestAdjuster(Map<String, Double> factors) implements DriverRequestAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(DriverRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
