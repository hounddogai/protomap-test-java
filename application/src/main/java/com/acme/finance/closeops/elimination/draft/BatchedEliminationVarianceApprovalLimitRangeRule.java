package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationVarianceApprovalLimitRangeRule(
        double min,
        double max) implements BatchedEliminationVarianceRule {
    @Override
    public List<String> check(BatchedEliminationVariance item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
