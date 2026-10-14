package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record RollingReconciliationSegmentRequiredNameRule(String message) implements RollingReconciliationSegmentRule {
    @Override
    public List<String> check(RollingReconciliationSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
