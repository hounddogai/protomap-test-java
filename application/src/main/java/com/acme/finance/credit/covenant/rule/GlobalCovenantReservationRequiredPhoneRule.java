package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalCovenantReservationRequiredPhoneRule(String message) implements GlobalCovenantReservationRule {
    @Override
    public List<String> check(GlobalCovenantReservation item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
