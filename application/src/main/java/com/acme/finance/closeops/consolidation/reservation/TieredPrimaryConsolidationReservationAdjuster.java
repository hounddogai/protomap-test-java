package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;

public record TieredPrimaryConsolidationReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryConsolidationReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
