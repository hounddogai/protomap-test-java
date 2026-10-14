package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingExposureBudgetDurationMinutesRangeRule(int min, int max) implements PendingExposureBudgetRule {
    @Override
    public List<String> check(PendingExposureBudget item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
