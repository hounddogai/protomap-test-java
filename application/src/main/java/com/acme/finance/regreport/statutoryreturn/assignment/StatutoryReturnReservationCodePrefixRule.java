package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StatutoryReturnReservationCodePrefixRule(String prefix) implements StatutoryReturnReservationRule {
    @Override
    public List<String> check(StatutoryReturnReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
