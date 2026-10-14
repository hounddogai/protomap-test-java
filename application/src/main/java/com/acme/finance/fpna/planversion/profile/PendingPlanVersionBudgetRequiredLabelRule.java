package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingPlanVersionBudgetRequiredLabelRule(String message) implements PendingPlanVersionBudgetRule {
    @Override
    public List<String> check(PendingPlanVersionBudget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
