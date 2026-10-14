package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionThresholdAttemptsRangeRule(int min, int max) implements GlobalPlanVersionThresholdRule {
    @Override
    public List<String> check(GlobalPlanVersionThreshold item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
