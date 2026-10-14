package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalRenewalAssignmentCodePrefixRule(String prefix) implements RegionalRenewalAssignmentRule {
    @Override
    public List<String> check(RegionalRenewalAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
