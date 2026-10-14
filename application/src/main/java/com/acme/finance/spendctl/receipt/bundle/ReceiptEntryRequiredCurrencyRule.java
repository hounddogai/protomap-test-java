package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptEntryRequiredCurrencyRule(String message) implements ReceiptEntryRule {
    @Override
    public List<String> check(ReceiptEntry item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
