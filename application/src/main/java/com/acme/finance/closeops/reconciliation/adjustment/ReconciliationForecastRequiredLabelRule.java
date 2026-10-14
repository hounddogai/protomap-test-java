package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationForecastRequiredLabelRule(String message) implements ReconciliationForecastRule {
    @Override
    public List<String> check(ReconciliationForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
