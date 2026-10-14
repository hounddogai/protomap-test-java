package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptCheckpointCodePrefixRule(String prefix) implements ReceiptCheckpointRule {
    @Override
    public List<String> check(ReceiptCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
