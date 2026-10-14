package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationForecastRequiredTitleRule(String message) implements ReconciliationForecastRule {
    @Override
    public List<String> check(ReconciliationForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
