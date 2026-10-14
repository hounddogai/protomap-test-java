package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBudgetRegionLengthRule(int maxLength) implements ManualPlanVersionBudgetRule {
    @Override
    public List<String> check(ManualPlanVersionBudget item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
