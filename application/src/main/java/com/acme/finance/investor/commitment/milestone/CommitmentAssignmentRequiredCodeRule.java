package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAssignmentRequiredCodeRule(String message) implements CommitmentAssignmentRule {
    @Override
    public List<String> check(CommitmentAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
