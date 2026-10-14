package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record RollingReceiptReservationTitleLengthRule(int maxLength) implements RollingReceiptReservationRule {
    @Override
    public List<String> check(RollingReceiptReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
