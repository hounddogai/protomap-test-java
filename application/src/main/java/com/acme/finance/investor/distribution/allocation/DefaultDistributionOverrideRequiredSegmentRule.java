package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record DefaultDistributionOverrideRequiredSegmentRule(
        String message) implements DefaultDistributionOverrideRule {
    @Override
    public List<String> check(DefaultDistributionOverride item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
