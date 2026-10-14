package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPerformanceObligationSegmentContactEmailLengthRule(
        int maxLength) implements LegacyPerformanceObligationSegmentRule {
    @Override
    public List<String> check(LegacyPerformanceObligationSegment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
