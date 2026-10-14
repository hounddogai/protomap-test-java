package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record AllocationTierRequiredLabelRule(String message) implements AllocationTierRule {
    @Override
    public List<String> check(AllocationTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
