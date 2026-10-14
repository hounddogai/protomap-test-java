package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.List;

public record TieredStrictCashPositionReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictCashPositionReservationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictCashPositionReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
