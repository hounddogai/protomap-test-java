package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record RollingSpendLimitPreferenceVisibleGuardRule(double limit) implements RollingSpendLimitPreferenceRule {
    @Override
    public List<String> check(RollingSpendLimitPreference item) {
        if (item.isVisible() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(String.format("ratio %s exceeds %s while visible", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
