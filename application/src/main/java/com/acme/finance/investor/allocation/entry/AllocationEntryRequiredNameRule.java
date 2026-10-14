package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public record AllocationEntryRequiredNameRule(String message) implements AllocationEntryRule {
    @Override
    public List<String> check(AllocationEntry item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
