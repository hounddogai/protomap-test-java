package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReconciliationOverrideCodeLengthRule(
        int maxLength) implements SeasonalReconciliationOverrideRule {
    @Override
    public List<String> check(SeasonalReconciliationOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
