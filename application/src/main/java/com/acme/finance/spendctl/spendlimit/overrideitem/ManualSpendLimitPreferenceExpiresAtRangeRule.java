package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualSpendLimitPreferenceExpiresAtRangeRule(int min, int max) implements ManualSpendLimitPreferenceRule {
    @Override
    public List<String> check(ManualSpendLimitPreference item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
