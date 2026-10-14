package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolNoticeNameLengthRule(int maxLength) implements TieredPoolNoticeRule {
    @Override
    public List<String> check(TieredPoolNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
