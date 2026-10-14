package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallMilestoneCodePrefixRule(String prefix) implements CapitalCallMilestoneRule {
    @Override
    public List<String> check(CapitalCallMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
