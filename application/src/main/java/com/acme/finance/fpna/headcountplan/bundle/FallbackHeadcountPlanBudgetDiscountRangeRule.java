package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanBudgetDiscountRangeRule(
        double min,
        double max) implements FallbackHeadcountPlanBudgetRule {
    @Override
    public List<String> check(FallbackHeadcountPlanBudget item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
