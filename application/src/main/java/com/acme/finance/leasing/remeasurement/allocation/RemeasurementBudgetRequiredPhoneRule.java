package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementBudgetRequiredPhoneRule(String message) implements RemeasurementBudgetRule {
    @Override
    public List<String> check(RemeasurementBudget item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
