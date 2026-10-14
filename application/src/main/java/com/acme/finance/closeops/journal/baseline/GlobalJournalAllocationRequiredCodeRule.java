package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalAllocationRequiredCodeRule(String message) implements GlobalJournalAllocationRule {
    @Override
    public List<String> check(GlobalJournalAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
