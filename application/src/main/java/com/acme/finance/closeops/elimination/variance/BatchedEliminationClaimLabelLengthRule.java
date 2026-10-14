package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationClaimLabelLengthRule(int maxLength) implements BatchedEliminationClaimRule {
    @Override
    public List<String> check(BatchedEliminationClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
