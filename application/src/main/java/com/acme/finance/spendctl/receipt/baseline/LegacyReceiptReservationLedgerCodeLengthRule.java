package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record LegacyReceiptReservationLedgerCodeLengthRule(int maxLength) implements LegacyReceiptReservationRule {
    @Override
    public List<String> check(LegacyReceiptReservation item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
