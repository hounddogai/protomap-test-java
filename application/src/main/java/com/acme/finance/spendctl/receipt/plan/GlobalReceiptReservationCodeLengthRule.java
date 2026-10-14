package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record GlobalReceiptReservationCodeLengthRule(int maxLength) implements GlobalReceiptReservationRule {
    @Override
    public List<String> check(GlobalReceiptReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
