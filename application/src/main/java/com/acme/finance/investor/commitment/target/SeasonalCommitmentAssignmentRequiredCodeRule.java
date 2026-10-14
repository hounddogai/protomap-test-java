package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentAssignmentRequiredCodeRule(String message) implements SeasonalCommitmentAssignmentRule {
    @Override
    public List<String> check(SeasonalCommitmentAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
