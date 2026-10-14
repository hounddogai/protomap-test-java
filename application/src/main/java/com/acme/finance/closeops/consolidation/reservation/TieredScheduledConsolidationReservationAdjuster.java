package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;

public record TieredScheduledConsolidationReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledConsolidationReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
