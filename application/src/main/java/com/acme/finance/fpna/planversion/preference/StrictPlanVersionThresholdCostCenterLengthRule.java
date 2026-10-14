package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionThresholdCostCenterLengthRule(int maxLength) implements StrictPlanVersionThresholdRule {
    @Override
    public List<String> check(StrictPlanVersionThreshold item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
