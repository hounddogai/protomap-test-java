package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanPolicyThresholdRangeRule(
        double min,
        double max) implements PendingHeadcountPlanPolicyRule {
    @Override
    public List<String> check(PendingHeadcountPlanPolicy item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
