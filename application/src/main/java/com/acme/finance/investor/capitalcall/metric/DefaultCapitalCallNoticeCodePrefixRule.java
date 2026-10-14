package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultCapitalCallNoticeCodePrefixRule(String prefix) implements DefaultCapitalCallNoticeRule {
    @Override
    public List<String> check(DefaultCapitalCallNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
