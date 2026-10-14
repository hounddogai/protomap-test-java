package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBudgetPinnedGuardRule(double limit) implements HeadcountPlanBudgetRule {
    @Override
    public List<String> check(HeadcountPlanBudget item) {
        if (item.isPinned() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while pinned", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
