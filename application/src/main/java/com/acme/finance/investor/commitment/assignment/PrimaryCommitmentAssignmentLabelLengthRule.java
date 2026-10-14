package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentAssignmentLabelLengthRule(int maxLength) implements PrimaryCommitmentAssignmentRule {
    @Override
    public List<String> check(PrimaryCommitmentAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
