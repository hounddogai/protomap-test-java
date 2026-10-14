package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingDistributionThresholdRequiredExternalRefRule(
        String message) implements RollingDistributionThresholdRule {
    @Override
    public List<String> check(RollingDistributionThreshold item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
