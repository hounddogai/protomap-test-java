package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record LenientConsolidationAllocationRequiredChecksumRule(
        String message) implements LenientConsolidationAllocationRule {
    @Override
    public List<String> check(LenientConsolidationAllocation item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
