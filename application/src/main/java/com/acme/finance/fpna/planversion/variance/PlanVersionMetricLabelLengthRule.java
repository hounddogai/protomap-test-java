package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMetricLabelLengthRule(int maxLength) implements PlanVersionMetricRule {
    @Override
    public List<String> check(PlanVersionMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
