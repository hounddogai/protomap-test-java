package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachSegmentRequiredCodeRule(String message) implements RollingPolicyBreachSegmentRule {
    @Override
    public List<String> check(RollingPolicyBreachSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
