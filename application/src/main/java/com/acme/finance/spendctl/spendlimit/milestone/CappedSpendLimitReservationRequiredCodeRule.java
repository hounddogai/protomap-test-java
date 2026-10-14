package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record CappedSpendLimitReservationRequiredCodeRule(String message) implements CappedSpendLimitReservationRule {
    @Override
    public List<String> check(CappedSpendLimitReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
