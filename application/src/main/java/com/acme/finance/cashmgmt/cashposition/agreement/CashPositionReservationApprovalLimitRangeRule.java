package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record CashPositionReservationApprovalLimitRangeRule(
        double min,
        double max) implements CashPositionReservationRule {
    @Override
    public List<String> check(CashPositionReservation item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
