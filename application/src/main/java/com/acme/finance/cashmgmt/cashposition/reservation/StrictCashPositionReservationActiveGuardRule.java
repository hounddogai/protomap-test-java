package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record StrictCashPositionReservationActiveGuardRule(int limit) implements StrictCashPositionReservationRule {
    @Override
    public List<String> check(StrictCashPositionReservation item) {
        if (item.isActive() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while active", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
