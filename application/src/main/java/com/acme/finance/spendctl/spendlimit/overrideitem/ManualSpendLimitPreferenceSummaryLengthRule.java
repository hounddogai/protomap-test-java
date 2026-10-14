package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualSpendLimitPreferenceSummaryLengthRule(int maxLength) implements ManualSpendLimitPreferenceRule {
    @Override
    public List<String> check(ManualSpendLimitPreference item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
