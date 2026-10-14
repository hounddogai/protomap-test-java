package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public record AllocationEntryCategoryLengthRule(int maxLength) implements AllocationEntryRule {
    @Override
    public List<String> check(AllocationEntry item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
