package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryCommitmentAssignmentCodePrefixRule(String prefix) implements PrimaryCommitmentAssignmentRule {
    @Override
    public List<String> check(PrimaryCommitmentAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
