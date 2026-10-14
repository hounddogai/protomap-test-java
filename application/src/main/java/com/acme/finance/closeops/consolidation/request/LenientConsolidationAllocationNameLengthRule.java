package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record LenientConsolidationAllocationNameLengthRule(
        int maxLength) implements LenientConsolidationAllocationRule {
    @Override
    public List<String> check(LenientConsolidationAllocation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
