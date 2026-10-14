package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPerformanceObligationSegmentOwnerIdLengthRule(
        int maxLength) implements LegacyPerformanceObligationSegmentRule {
    @Override
    public List<String> check(LegacyPerformanceObligationSegment item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
