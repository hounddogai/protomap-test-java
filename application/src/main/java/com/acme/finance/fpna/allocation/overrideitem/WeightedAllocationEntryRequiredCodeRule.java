package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationEntryRequiredCodeRule(String message) implements WeightedAllocationEntryRule {
    @Override
    public List<String> check(WeightedAllocationEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
