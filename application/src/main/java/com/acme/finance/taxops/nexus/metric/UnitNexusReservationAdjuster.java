package com.acme.finance.taxops.nexus.metric;

import java.util.Map;

public record UnitNexusReservationAdjuster(Map<String, Double> factors) implements NexusReservationModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(NexusReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
