package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationRequestTaxRateRangeRule(
        double min,
        double max) implements BatchedReconciliationRequestRule {
    @Override
    public List<String> check(BatchedReconciliationRequest item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
