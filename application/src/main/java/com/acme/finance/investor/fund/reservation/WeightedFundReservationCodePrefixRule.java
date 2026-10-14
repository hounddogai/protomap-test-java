package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedFundReservationCodePrefixRule(String prefix) implements WeightedFundReservationRule {
    @Override
    public List<String> check(WeightedFundReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
