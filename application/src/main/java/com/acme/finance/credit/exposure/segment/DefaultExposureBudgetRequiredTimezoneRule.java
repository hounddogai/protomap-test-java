package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record DefaultExposureBudgetRequiredTimezoneRule(String message) implements DefaultExposureBudgetRule {
    @Override
    public List<String> check(DefaultExposureBudget item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
