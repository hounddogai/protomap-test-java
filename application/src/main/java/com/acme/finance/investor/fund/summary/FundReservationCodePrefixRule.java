package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FundReservationCodePrefixRule(String prefix) implements FundReservationRule {
    @Override
    public List<String> check(FundReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
