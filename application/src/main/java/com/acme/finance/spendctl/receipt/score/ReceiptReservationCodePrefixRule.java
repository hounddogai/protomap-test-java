package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptReservationCodePrefixRule(String prefix) implements ReceiptReservationRule {
    @Override
    public List<String> check(ReceiptReservation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
