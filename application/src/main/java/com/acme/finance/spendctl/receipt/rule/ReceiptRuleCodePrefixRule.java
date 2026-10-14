package com.acme.finance.spendctl.receipt.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptRuleCodePrefixRule(String prefix) implements ReceiptRuleRule {
    @Override
    public List<String> check(ReceiptRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
