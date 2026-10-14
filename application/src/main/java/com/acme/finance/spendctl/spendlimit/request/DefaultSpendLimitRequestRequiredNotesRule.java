package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitRequestRequiredNotesRule(String message) implements DefaultSpendLimitRequestRule {
    @Override
    public List<String> check(DefaultSpendLimitRequest item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
