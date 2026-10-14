package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitPreferenceOwnerIdLengthRule(int maxLength) implements SpendLimitPreferenceRule {
    @Override
    public List<String> check(SpendLimitPreference item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
