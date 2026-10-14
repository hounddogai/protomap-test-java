package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record WeightedVarianceBundleRequiredTimezoneRule(String message) implements WeightedVarianceBundleRule {
    @Override
    public List<String> check(WeightedVarianceBundle item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
