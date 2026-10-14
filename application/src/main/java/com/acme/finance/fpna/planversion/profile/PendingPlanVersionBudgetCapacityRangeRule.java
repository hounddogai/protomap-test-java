package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingPlanVersionBudgetCapacityRangeRule(int min, int max) implements PendingPlanVersionBudgetRule {
    @Override
    public List<String> check(PendingPlanVersionBudget item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
