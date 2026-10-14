package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public record NexusAllocationRequiredCodeRule(String message) implements NexusAllocationRule {
    @Override
    public List<String> check(NexusAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
