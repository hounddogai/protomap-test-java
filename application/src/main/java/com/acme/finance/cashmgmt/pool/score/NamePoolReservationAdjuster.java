package com.acme.finance.cashmgmt.pool.score;

import java.util.Map;

public record NamePoolReservationAdjuster(Map<String, Double> factors) implements PoolReservationFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PoolReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
