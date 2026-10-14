package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentAssignmentCodeLengthRule(int maxLength) implements PrimaryCommitmentAssignmentRule {
    @Override
    public List<String> check(PrimaryCommitmentAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
