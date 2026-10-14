package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentAssignmentActiveGuardRule(int limit) implements PrimaryCommitmentAssignmentRule {
    @Override
    public List<String> check(PrimaryCommitmentAssignment item) {
        if (item.isActive() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while active", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
