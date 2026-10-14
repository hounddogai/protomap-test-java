package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementBudgetCodePrefixRule(String prefix) implements RemeasurementBudgetRule {
    @Override
    public List<String> check(RemeasurementBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
