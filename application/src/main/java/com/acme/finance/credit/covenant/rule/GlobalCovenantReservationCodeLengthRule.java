package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record GlobalCovenantReservationCodeLengthRule(int maxLength) implements GlobalCovenantReservationRule {
    @Override
    public List<String> check(GlobalCovenantReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
