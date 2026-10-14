package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationAllocationCounterpartyLengthRule(
        int maxLength) implements FallbackConsolidationAllocationRule {
    @Override
    public List<String> check(FallbackConsolidationAllocation item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
