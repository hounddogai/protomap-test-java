package com.acme.finance.fpna.driver.milestone;

import java.util.List;

public record TieredDriverAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DriverAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DriverAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
