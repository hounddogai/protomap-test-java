package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingExposureBudgetQuantityRangeRule(int min, int max) implements PendingExposureBudgetRule {
    @Override
    public List<String> check(PendingExposureBudget item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
