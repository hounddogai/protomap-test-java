package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationQuotaRequiredSegmentRule(String message) implements PerformanceObligationQuotaRule {
    @Override
    public List<String> check(PerformanceObligationQuota item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
