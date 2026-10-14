package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledRenewalAssignmentCodePrefixRule(String prefix) implements ScheduledRenewalAssignmentRule {
    @Override
    public List<String> check(ScheduledRenewalAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
