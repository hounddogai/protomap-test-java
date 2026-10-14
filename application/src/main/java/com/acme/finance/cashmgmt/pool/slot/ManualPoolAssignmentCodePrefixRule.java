package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPoolAssignmentCodePrefixRule(String prefix) implements ManualPoolAssignmentRule {
    @Override
    public List<String> check(ManualPoolAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
