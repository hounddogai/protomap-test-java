package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationAdjustmentRequiredLabelRule(String message) implements AllocationAdjustmentRule {
    @Override
    public List<String> check(AllocationAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
