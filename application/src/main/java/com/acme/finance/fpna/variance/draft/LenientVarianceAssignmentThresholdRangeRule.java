package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceAssignmentThresholdRangeRule(
        double min,
        double max) implements LenientVarianceAssignmentRule {
    @Override
    public List<String> check(LenientVarianceAssignment item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
