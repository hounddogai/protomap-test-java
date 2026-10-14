package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveReceiptRequestCodePrefixRule(String prefix) implements AdaptiveReceiptRequestRule {
    @Override
    public List<String> check(AdaptiveReceiptRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
