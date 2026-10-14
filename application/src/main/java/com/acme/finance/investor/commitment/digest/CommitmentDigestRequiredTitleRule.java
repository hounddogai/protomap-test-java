package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public record CommitmentDigestRequiredTitleRule(String message) implements CommitmentDigestRule {
    @Override
    public List<String> check(CommitmentDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
