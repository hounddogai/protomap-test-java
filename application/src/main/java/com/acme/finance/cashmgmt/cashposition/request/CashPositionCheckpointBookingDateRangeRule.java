package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record CashPositionCheckpointBookingDateRangeRule(int min, int max) implements CashPositionCheckpointRule {
    @Override
    public List<String> check(CashPositionCheckpoint item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
