package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionSummaryRequiredTimezoneRule(String message) implements DistributionSummaryRule {
    @Override
    public List<String> check(DistributionSummary item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
