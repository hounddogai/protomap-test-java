package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionThresholdRequiredPhoneRule(String message) implements TieredPlanVersionThresholdRule {
    @Override
    public List<String> check(TieredPlanVersionThreshold item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
