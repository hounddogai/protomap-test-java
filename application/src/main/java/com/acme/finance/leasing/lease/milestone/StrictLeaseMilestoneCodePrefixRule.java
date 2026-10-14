package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictLeaseMilestoneCodePrefixRule(String prefix) implements StrictLeaseMilestoneRule {
    @Override
    public List<String> check(StrictLeaseMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
