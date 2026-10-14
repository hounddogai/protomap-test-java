package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachSegmentRequiredCountryRule(String message) implements RollingPolicyBreachSegmentRule {
    @Override
    public List<String> check(RollingPolicyBreachSegment item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
