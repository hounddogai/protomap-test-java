package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record StrictCashPositionReservationCodeLengthRule(int maxLength) implements StrictCashPositionReservationRule {
    @Override
    public List<String> check(StrictCashPositionReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
