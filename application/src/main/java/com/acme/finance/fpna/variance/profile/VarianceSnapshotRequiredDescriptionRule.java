package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record VarianceSnapshotRequiredDescriptionRule(String message) implements VarianceSnapshotRule {
    @Override
    public List<String> check(VarianceSnapshot item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
