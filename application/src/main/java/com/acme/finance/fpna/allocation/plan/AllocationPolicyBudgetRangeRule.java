package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public record AllocationPolicyBudgetRangeRule(double min, double max) implements AllocationPolicyRule {
    @Override
    public List<String> check(AllocationPolicy item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
