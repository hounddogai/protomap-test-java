package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record GlobalReceiptReservationRequiredLedgerCodeRule(String message) implements GlobalReceiptReservationRule {
    @Override
    public List<String> check(GlobalReceiptReservation item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
