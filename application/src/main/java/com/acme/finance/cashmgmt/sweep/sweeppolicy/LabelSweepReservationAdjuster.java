package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.Map;

public record LabelSweepReservationAdjuster(Map<String, Double> factors) implements SweepReservationAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SweepReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
