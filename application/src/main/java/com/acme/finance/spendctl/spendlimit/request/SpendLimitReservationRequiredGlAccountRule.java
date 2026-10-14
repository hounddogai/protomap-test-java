package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitReservationRequiredGlAccountRule(String message) implements SpendLimitReservationRule {
    @Override
    public List<String> check(SpendLimitReservation item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
