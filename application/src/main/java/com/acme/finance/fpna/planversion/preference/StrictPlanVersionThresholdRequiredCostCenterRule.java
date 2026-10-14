package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionThresholdRequiredCostCenterRule(
        String message) implements StrictPlanVersionThresholdRule {
    @Override
    public List<String> check(StrictPlanVersionThreshold item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
