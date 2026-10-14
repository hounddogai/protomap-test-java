package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CommitmentDigestCodePrefixRule(String prefix) implements CommitmentDigestRule {
    @Override
    public List<String> check(CommitmentDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
