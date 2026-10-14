package com.acme.finance.fpna.driver.window;

import java.util.Map;

public record SegmentDriverExceptionAdjuster(Map<String, Double> factors) implements DriverExceptionModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(DriverException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
