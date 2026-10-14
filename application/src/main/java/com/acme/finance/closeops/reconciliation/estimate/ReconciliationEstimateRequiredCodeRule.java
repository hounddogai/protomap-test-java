package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationEstimateRequiredCodeRule(String message) implements ReconciliationEstimateRule {
    @Override
    public List<String> check(ReconciliationEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
