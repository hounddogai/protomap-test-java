package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;

public record TieredGlobalAllocationWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalAllocationWindowStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalAllocationWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
