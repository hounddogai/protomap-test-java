package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationVarianceStartsAtRangeRule(int min, int max) implements ConsolidationVarianceRule {
    @Override
    public List<String> check(ConsolidationVariance item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
