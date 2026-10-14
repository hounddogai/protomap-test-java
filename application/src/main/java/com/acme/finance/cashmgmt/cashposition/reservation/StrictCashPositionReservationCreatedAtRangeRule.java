package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record StrictCashPositionReservationCreatedAtRangeRule(
        int min,
        int max) implements StrictCashPositionReservationRule {
    @Override
    public List<String> check(StrictCashPositionReservation item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
