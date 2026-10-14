package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptBaselineCodePrefixRule(String prefix) implements ReceiptBaselineRule {
    @Override
    public List<String> check(ReceiptBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
