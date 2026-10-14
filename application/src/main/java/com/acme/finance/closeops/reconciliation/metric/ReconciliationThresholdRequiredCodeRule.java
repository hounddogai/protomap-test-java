package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationThresholdRequiredCodeRule(String message) implements ReconciliationThresholdRule {
    @Override
    public List<String> check(ReconciliationThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
