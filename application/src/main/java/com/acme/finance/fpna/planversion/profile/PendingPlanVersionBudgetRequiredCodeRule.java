package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingPlanVersionBudgetRequiredCodeRule(String message) implements PendingPlanVersionBudgetRule {
    @Override
    public List<String> check(PendingPlanVersionBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
