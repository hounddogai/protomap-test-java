package com.acme.finance.cashmgmt.forecast.plan;

import java.util.Map;

public record UnitRegionalForecastMilestoneAdjuster(
        Map<String, Double> factors) implements RegionalForecastMilestoneModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalForecastMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
