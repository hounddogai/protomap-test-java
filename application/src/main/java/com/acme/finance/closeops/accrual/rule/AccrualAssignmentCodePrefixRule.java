package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualAssignmentCodePrefixRule(String prefix) implements AccrualAssignmentRule {
    @Override
    public List<String> check(AccrualAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
