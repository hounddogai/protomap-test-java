package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantReservationCodePrefixRule(String prefix) implements CovenantReservationRule {
    @Override
    public List<String> check(CovenantReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
