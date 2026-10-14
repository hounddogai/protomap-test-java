package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationRollupRequiredCostCenterRule(String message) implements AllocationRollupRule {
    @Override
    public List<String> check(AllocationRollup item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
