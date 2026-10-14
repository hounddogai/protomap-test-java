package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalMetricRequiredSegmentRule(String message) implements RenewalMetricRule {
    @Override
    public List<String> check(RenewalMetric item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
