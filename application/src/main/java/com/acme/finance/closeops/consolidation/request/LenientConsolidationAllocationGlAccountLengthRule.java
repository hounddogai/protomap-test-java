package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record LenientConsolidationAllocationGlAccountLengthRule(
        int maxLength) implements LenientConsolidationAllocationRule {
    @Override
    public List<String> check(LenientConsolidationAllocation item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
