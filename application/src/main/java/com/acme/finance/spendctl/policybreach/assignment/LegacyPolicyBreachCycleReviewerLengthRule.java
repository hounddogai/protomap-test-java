package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachCycleReviewerLengthRule(int maxLength) implements LegacyPolicyBreachCycleRule {
    @Override
    public List<String> check(LegacyPolicyBreachCycle item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
