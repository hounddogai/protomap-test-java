package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolNoticeCodeLengthRule(int maxLength) implements TieredPoolNoticeRule {
    @Override
    public List<String> check(TieredPoolNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
