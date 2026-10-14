package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionThresholdRequiredCodeRule(String message) implements StrictPlanVersionThresholdRule {
    @Override
    public List<String> check(StrictPlanVersionThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
