package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalRollupUpdatedAtRangeRule(int min, int max) implements RenewalRollupRule {
    @Override
    public List<String> check(RenewalRollup item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
