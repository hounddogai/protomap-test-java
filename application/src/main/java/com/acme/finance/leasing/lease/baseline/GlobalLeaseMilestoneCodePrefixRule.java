package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalLeaseMilestoneCodePrefixRule(String prefix) implements GlobalLeaseMilestoneRule {
    @Override
    public List<String> check(GlobalLeaseMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
