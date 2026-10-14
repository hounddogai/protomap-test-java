package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualNoticeCodePrefixRule(String prefix) implements AccrualNoticeRule {
    @Override
    public List<String> check(AccrualNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
