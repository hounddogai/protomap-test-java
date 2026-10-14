package com.acme.finance.fpna.allocation.bundle;

import java.util.Map;

public record CountryWeightedAllocationScheduleAdjuster(
        Map<String, Double> factors) implements WeightedAllocationScheduleAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedAllocationSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
