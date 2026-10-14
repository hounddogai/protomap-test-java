package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceMetricRequiredGlAccountRule(String message) implements VarianceMetricRule {
    @Override
    public List<String> check(VarianceMetric item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
