package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAllocationCostCenterLengthRule(int maxLength) implements ConsolidationAllocationRule {
    @Override
    public List<String> check(ConsolidationAllocation item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
