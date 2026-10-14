package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBudgetBatchSizeRangeRule(int min, int max) implements HeadcountPlanBudgetRule {
    @Override
    public List<String> check(HeadcountPlanBudget item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
