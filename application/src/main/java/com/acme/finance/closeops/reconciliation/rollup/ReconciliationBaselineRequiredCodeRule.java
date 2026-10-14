package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBaselineRequiredCodeRule(String message) implements ReconciliationBaselineRule {
    @Override
    public List<String> check(ReconciliationBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
