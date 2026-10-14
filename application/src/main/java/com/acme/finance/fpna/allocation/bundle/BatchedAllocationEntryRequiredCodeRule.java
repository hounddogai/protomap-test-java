package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationEntryRequiredCodeRule(String message) implements BatchedAllocationEntryRule {
    @Override
    public List<String> check(BatchedAllocationEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
