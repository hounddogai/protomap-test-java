package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationRuleMaximumRangeRule(
        double min,
        double max) implements LenientReconciliationRuleRule {
    @Override
    public List<String> check(LenientReconciliationRule item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
