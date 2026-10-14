package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PoolNoticeCodePrefixRule(String prefix) implements PoolNoticeRule {
    @Override
    public List<String> check(PoolNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
