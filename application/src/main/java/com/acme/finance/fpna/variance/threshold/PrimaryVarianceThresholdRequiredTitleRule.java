package com.acme.finance.fpna.variance.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceThresholdRequiredTitleRule(String message) implements PrimaryVarianceThresholdRule {
    @Override
    public List<String> check(PrimaryVarianceThreshold item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
