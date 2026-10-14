package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitPreferenceBatchSizeRangeRule(
        int min,
        int max) implements DefaultSpendLimitPreferenceRule {
    @Override
    public List<String> check(DefaultSpendLimitPreference item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
