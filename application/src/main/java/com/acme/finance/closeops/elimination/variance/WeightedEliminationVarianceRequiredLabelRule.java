package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedEliminationVarianceRequiredLabelRule(String message) implements WeightedEliminationVarianceRule {
    @Override
    public List<String> check(WeightedEliminationVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
