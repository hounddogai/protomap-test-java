package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachMetricRequiredSegmentRule(String message) implements CappedPolicyBreachMetricRule {
    @Override
    public List<String> check(CappedPolicyBreachMetric item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
