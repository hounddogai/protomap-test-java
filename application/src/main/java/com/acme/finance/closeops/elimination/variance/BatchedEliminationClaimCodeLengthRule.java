package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationClaimCodeLengthRule(int maxLength) implements BatchedEliminationClaimRule {
    @Override
    public List<String> check(BatchedEliminationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
