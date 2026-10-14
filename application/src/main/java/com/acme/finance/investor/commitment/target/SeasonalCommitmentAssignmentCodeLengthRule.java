package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentAssignmentCodeLengthRule(int maxLength) implements SeasonalCommitmentAssignmentRule {
    @Override
    public List<String> check(SeasonalCommitmentAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
