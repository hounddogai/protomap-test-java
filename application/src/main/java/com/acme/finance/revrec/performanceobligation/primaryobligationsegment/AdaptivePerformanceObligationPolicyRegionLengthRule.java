package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationPolicyRegionLengthRule(
        int maxLength) implements AdaptivePerformanceObligationPolicyRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationPolicy item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
