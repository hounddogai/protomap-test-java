package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationAllocationChecksumLengthRule(
        int maxLength) implements ScheduledConsolidationAllocationRule {
    @Override
    public List<String> check(ScheduledConsolidationAllocation item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
