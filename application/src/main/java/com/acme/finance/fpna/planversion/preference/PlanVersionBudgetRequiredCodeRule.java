package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionBudgetRequiredCodeRule(String message) implements PlanVersionBudgetRule {
    @Override
    public List<String> check(PlanVersionBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
