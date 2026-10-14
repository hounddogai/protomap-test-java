package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAllocationRequiredCostCenterRule(
        String message) implements PendingConsolidationAllocationRule {
    @Override
    public List<String> check(PendingConsolidationAllocation item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
