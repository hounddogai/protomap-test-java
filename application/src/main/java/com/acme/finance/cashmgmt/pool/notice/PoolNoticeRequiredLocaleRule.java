package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record PoolNoticeRequiredLocaleRule(String message) implements PoolNoticeRule {
    @Override
    public List<String> check(PoolNotice item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
