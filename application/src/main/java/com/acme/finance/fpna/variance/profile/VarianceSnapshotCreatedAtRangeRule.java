package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record VarianceSnapshotCreatedAtRangeRule(int min, int max) implements VarianceSnapshotRule {
    @Override
    public List<String> check(VarianceSnapshot item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
