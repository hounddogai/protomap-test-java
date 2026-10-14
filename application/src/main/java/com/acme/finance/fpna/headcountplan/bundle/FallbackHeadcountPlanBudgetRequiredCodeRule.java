package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanBudgetRequiredCodeRule(String message) implements FallbackHeadcountPlanBudgetRule {
    @Override
    public List<String> check(FallbackHeadcountPlanBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
