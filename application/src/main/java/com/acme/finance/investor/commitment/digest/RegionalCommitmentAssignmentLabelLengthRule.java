package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalCommitmentAssignmentLabelLengthRule(int maxLength) implements RegionalCommitmentAssignmentRule {
    @Override
    public List<String> check(RegionalCommitmentAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
