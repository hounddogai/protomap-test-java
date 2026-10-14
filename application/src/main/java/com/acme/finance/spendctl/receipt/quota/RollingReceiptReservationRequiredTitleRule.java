package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record RollingReceiptReservationRequiredTitleRule(String message) implements RollingReceiptReservationRule {
    @Override
    public List<String> check(RollingReceiptReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
