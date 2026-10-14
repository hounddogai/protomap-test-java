package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentAssignmentGlAccountLengthRule(
        int maxLength) implements SeasonalCommitmentAssignmentRule {
    @Override
    public List<String> check(SeasonalCommitmentAssignment item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
