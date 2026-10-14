package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryReceiptRuleCodePrefixRule(String prefix) implements PrimaryReceiptRuleRule {
    @Override
    public List<String> check(PrimaryReceiptRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
