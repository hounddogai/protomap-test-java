package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentAllocationCodePrefixRule(String prefix) implements CommitmentAllocationRule {
    @Override
    public List<String> check(CommitmentAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
