package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAssignmentLabelLengthRule(int maxLength) implements CommitmentAssignmentRule {
    @Override
    public List<String> check(CommitmentAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
