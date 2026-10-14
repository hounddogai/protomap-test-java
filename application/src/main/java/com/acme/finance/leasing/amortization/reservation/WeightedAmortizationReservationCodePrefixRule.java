package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedAmortizationReservationCodePrefixRule(
        String prefix) implements WeightedAmortizationReservationRule {
    @Override
    public List<String> check(WeightedAmortizationReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
