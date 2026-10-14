package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPreferenceAmountRangeRule(double min, double max) implements ReconciliationPreferenceRule {
    @Override
    public List<String> check(ReconciliationPreference item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
