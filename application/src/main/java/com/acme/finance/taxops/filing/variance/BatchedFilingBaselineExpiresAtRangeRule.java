package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedFilingBaselineExpiresAtRangeRule(int min, int max) implements BatchedFilingBaselineRule {
    @Override
    public List<String> check(BatchedFilingBaseline item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
