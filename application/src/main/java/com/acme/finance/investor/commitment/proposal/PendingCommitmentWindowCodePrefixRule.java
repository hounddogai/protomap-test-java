package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingCommitmentWindowCodePrefixRule(String prefix) implements PendingCommitmentWindowRule {
    @Override
    public List<String> check(PendingCommitmentWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
