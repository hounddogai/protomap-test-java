package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalAllocationRequiredCategoryRule(String message) implements JournalAllocationRule {
    @Override
    public List<String> check(JournalAllocation item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
