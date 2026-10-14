package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationVarianceRequiredCodeRule(String message) implements BatchedEliminationVarianceRule {
    @Override
    public List<String> check(BatchedEliminationVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
