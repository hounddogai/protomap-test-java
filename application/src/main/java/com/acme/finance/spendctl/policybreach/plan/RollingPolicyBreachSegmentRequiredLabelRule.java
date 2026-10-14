package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachSegmentRequiredLabelRule(String message) implements RollingPolicyBreachSegmentRule {
    @Override
    public List<String> check(RollingPolicyBreachSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
