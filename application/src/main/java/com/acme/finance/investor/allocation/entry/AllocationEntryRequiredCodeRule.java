package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public record AllocationEntryRequiredCodeRule(String message) implements AllocationEntryRule {
    @Override
    public List<String> check(AllocationEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
