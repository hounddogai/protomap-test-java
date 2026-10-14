package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReceiptNoticeCodePrefixRule(String prefix) implements ReceiptNoticeRule {
    @Override
    public List<String> check(ReceiptNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
