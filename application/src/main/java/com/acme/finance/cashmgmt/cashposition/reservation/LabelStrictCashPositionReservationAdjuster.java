package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.Map;

public record LabelStrictCashPositionReservationAdjuster(
        Map<String, Double> factors) implements StrictCashPositionReservationModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictCashPositionReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
