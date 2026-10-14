package com.acme.finance.fpna.driver.milestone;

import java.util.Map;

public record NameDriverAllocationAdjuster(Map<String, Double> factors) implements DriverAllocationAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DriverAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
