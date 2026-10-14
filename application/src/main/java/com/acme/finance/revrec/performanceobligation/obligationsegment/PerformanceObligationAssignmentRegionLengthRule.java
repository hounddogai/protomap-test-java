package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAssignmentRegionLengthRule(
        int maxLength) implements PerformanceObligationAssignmentRule {
    @Override
    public List<String> check(PerformanceObligationAssignment item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
