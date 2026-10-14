package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAllocationRequiredTitleRule(String message) implements ConsolidationAllocationRule {
    @Override
    public List<String> check(ConsolidationAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
