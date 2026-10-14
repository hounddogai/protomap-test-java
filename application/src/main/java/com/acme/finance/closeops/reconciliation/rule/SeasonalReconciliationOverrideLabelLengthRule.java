package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReconciliationOverrideLabelLengthRule(
        int maxLength) implements SeasonalReconciliationOverrideRule {
    @Override
    public List<String> check(SeasonalReconciliationOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
