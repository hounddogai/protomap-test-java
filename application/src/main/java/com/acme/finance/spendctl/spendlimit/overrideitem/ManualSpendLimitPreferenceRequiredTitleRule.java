package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualSpendLimitPreferenceRequiredTitleRule(String message) implements ManualSpendLimitPreferenceRule {
    @Override
    public List<String> check(ManualSpendLimitPreference item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
