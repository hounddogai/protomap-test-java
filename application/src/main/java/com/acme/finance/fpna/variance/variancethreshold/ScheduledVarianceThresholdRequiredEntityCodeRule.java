package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledVarianceThresholdRequiredEntityCodeRule(
        String message) implements ScheduledVarianceThresholdRule {
    @Override
    public List<String> check(ScheduledVarianceThreshold item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
