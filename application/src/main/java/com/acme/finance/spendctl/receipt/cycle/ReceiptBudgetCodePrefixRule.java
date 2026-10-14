package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptBudgetCodePrefixRule(String prefix) implements ReceiptBudgetRule {
    @Override
    public List<String> check(ReceiptBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
