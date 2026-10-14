package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationAllocationApprovalLimitRangeRule(
        double min,
        double max) implements FallbackConsolidationAllocationRule {
    @Override
    public List<String> check(FallbackConsolidationAllocation item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
