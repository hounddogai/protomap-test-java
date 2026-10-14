package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionSummaryRequiredSegmentRule(String message) implements DistributionSummaryRule {
    @Override
    public List<String> check(DistributionSummary item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
