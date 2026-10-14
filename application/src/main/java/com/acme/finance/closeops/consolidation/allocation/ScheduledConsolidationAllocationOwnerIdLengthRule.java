package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationAllocationOwnerIdLengthRule(
        int maxLength) implements ScheduledConsolidationAllocationRule {
    @Override
    public List<String> check(ScheduledConsolidationAllocation item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
