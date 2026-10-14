package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedAmortizationReservationCodePrefixRule(String prefix) implements CappedAmortizationReservationRule {
    @Override
    public List<String> check(CappedAmortizationReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
