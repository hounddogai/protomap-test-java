package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationClaimRequiredCodeRule(String message) implements BatchedEliminationClaimRule {
    @Override
    public List<String> check(BatchedEliminationClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
