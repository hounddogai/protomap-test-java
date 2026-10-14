package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationEntryRequiredLocaleRule(String message) implements BatchedAllocationEntryRule {
    @Override
    public List<String> check(BatchedAllocationEntry item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
