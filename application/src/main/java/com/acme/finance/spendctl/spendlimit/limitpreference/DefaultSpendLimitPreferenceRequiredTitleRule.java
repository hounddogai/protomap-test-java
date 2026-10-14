package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitPreferenceRequiredTitleRule(String message) implements DefaultSpendLimitPreferenceRule {
    @Override
    public List<String> check(DefaultSpendLimitPreference item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
