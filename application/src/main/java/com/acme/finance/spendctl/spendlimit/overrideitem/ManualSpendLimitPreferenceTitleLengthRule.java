package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualSpendLimitPreferenceTitleLengthRule(int maxLength) implements ManualSpendLimitPreferenceRule {
    @Override
    public List<String> check(ManualSpendLimitPreference item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
