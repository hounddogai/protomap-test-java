package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDistributionBudgetArchivedGuardRule(double limit) implements SeasonalDistributionBudgetRule {
    @Override
    public List<String> check(SeasonalDistributionBudget item) {
        if (item.isArchived() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while archived", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
