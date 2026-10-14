package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record AllocationMappingBudgetRangeRule(double min, double max) implements AllocationMappingRule {
    @Override
    public List<String> check(AllocationMapping item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
