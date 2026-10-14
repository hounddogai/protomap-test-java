package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementBudgetRequiredCodeRule(String message) implements RemeasurementBudgetRule {
    @Override
    public List<String> check(RemeasurementBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
