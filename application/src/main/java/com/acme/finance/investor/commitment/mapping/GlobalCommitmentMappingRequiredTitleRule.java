package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentMappingRequiredTitleRule(String message) implements GlobalCommitmentMappingRule {
    @Override
    public List<String> check(GlobalCommitmentMapping item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
