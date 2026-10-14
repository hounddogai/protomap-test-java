package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCovenantNoticeCodePrefixRule(String prefix) implements SeasonalCovenantNoticeRule {
    @Override
    public List<String> check(SeasonalCovenantNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
