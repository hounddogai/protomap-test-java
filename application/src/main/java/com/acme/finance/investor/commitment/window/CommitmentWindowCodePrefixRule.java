package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentWindowCodePrefixRule(String prefix) implements CommitmentWindowRule {
    @Override
    public List<String> check(CommitmentWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
