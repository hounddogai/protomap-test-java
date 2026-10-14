package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanBudgetCategoryLengthRule(int maxLength) implements FallbackHeadcountPlanBudgetRule {
    @Override
    public List<String> check(FallbackHeadcountPlanBudget item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
