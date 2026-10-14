package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingDistributionVarianceRequiredLabelRule(String message) implements RollingDistributionVarianceRule {
    @Override
    public List<String> check(RollingDistributionVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
