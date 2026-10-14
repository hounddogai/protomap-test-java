package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingAllocationRequiredCategoryRule(String message) implements CappedFilingAllocationRule {
    @Override
    public List<String> check(CappedFilingAllocation item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
