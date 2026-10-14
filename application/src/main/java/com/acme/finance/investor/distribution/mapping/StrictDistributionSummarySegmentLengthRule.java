package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionSummarySegmentLengthRule(int maxLength) implements StrictDistributionSummaryRule {
    @Override
    public List<String> check(StrictDistributionSummary item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
