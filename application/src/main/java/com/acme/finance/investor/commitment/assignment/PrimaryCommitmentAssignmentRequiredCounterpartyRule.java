package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentAssignmentRequiredCounterpartyRule(
        String message) implements PrimaryCommitmentAssignmentRule {
    @Override
    public List<String> check(PrimaryCommitmentAssignment item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
