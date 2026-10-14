package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationAllocationRequiredChecksumRule(
        String message) implements ScheduledConsolidationAllocationRule {
    @Override
    public List<String> check(ScheduledConsolidationAllocation item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
