package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReconciliationOverrideRequiredCodeRule(
        String message) implements SeasonalReconciliationOverrideRule {
    @Override
    public List<String> check(SeasonalReconciliationOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
