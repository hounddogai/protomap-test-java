package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingReservationCodePrefixRule(String prefix) implements FilingReservationRule {
    @Override
    public List<String> check(FilingReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
