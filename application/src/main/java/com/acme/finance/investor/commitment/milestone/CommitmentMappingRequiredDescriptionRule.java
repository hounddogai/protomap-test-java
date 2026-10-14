package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public record CommitmentMappingRequiredDescriptionRule(String message) implements CommitmentMappingRule {
    @Override
    public List<String> check(CommitmentMapping item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
