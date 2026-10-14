package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationAdjustmentRequiredLabelRule(String message) implements CappedAllocationAdjustmentRule {
    @Override
    public List<String> check(CappedAllocationAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
