package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedPeriodCloseMilestoneCodePrefixRule(String prefix) implements BatchedPeriodCloseMilestoneRule {
    @Override
    public List<String> check(BatchedPeriodCloseMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
