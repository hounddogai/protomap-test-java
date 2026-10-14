package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAllocationRequiredCodeRule(String message) implements ConsolidationAllocationRule {
    @Override
    public List<String> check(ConsolidationAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
