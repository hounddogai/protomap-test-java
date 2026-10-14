package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitPreferenceCodeLengthRule(int maxLength) implements DefaultSpendLimitPreferenceRule {
    @Override
    public List<String> check(DefaultSpendLimitPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
