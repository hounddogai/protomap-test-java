package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingDistributionThresholdRequiredLabelRule(
        String message) implements RollingDistributionThresholdRule {
    @Override
    public List<String> check(RollingDistributionThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
