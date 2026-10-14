package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationAllocationTitleLengthRule(
        int maxLength) implements FallbackConsolidationAllocationRule {
    @Override
    public List<String> check(FallbackConsolidationAllocation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
