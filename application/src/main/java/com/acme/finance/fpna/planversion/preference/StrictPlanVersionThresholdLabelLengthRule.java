package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionThresholdLabelLengthRule(int maxLength) implements StrictPlanVersionThresholdRule {
    @Override
    public List<String> check(StrictPlanVersionThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
