package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record RollingSpendLimitPreferenceLimitRangeRule(int min, int max) implements RollingSpendLimitPreferenceRule {
    @Override
    public List<String> check(RollingSpendLimitPreference item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
