package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PeriodCloseAssignmentCodePrefixRule(String prefix) implements PeriodCloseAssignmentRule {
    @Override
    public List<String> check(PeriodCloseAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
