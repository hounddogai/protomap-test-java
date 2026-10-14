package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record NexusAllocationSummaryLengthRule(int maxLength) implements NexusAllocationRule {
    @Override
    public List<String> check(NexusAllocation item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
