package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record StrictPoolOverrideEntityCodeLengthRule(int maxLength) implements StrictPoolOverrideRule {
    @Override
    public List<String> check(StrictPoolOverride item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
