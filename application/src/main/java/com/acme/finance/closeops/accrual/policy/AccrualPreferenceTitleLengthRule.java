package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public record AccrualPreferenceTitleLengthRule(int maxLength) implements AccrualPreferenceRule {
    @Override
    public List<String> check(AccrualPreference item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
