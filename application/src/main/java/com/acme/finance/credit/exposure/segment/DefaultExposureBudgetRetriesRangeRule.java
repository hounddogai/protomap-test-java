package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record DefaultExposureBudgetRetriesRangeRule(int min, int max) implements DefaultExposureBudgetRule {
    @Override
    public List<String> check(DefaultExposureBudget item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
