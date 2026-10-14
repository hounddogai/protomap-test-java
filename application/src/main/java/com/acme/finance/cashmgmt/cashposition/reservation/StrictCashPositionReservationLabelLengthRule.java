package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record StrictCashPositionReservationLabelLengthRule(int maxLength) implements StrictCashPositionReservationRule {
    @Override
    public List<String> check(StrictCashPositionReservation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
