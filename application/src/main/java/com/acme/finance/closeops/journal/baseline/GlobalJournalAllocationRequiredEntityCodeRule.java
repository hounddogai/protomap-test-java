package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalAllocationRequiredEntityCodeRule(String message) implements GlobalJournalAllocationRule {
    @Override
    public List<String> check(GlobalJournalAllocation item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
