package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentClaimCodePrefixRule(String prefix) implements CommitmentClaimRule {
    @Override
    public List<String> check(CommitmentClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
