package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;

public record TieredScheduledSweepTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledSweepTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledSweepTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
