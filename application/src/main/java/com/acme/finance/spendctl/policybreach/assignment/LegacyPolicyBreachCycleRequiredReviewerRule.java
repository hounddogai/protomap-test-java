package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachCycleRequiredReviewerRule(String message) implements LegacyPolicyBreachCycleRule {
    @Override
    public List<String> check(LegacyPolicyBreachCycle item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
