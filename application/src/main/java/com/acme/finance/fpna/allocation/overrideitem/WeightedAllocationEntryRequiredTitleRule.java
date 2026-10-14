package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationEntryRequiredTitleRule(String message) implements WeightedAllocationEntryRule {
    @Override
    public List<String> check(WeightedAllocationEntry item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
