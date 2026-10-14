package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingReceiptReservationCodePrefixRule(String prefix) implements RollingReceiptReservationRule {
    @Override
    public List<String> check(RollingReceiptReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
