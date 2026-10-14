package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCapitalCallReservationCodePrefixRule(
        String prefix) implements SeasonalCapitalCallReservationRule {
    @Override
    public List<String> check(SeasonalCapitalCallReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
