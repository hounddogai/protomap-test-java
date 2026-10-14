package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitScheduleCodePrefixRule(String prefix) implements SpendLimitScheduleRule {
    @Override
    public List<String> check(SpendLimitSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
