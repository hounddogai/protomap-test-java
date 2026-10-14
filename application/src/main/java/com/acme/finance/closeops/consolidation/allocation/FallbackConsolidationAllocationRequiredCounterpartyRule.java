package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationAllocationRequiredCounterpartyRule(
        String message) implements FallbackConsolidationAllocationRule {
    @Override
    public List<String> check(FallbackConsolidationAllocation item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
