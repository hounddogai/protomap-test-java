package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record StrictPoolOverrideTitleLengthRule(int maxLength) implements StrictPoolOverrideRule {
    @Override
    public List<String> check(StrictPoolOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
