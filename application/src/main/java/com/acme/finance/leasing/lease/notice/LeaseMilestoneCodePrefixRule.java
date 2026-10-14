package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LeaseMilestoneCodePrefixRule(String prefix) implements LeaseMilestoneRule {
    @Override
    public List<String> check(LeaseMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
