package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.List;

public record CommitmentTierRequiredCodeRule(String message) implements CommitmentTierRule {
    @Override
    public List<String> check(CommitmentTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
