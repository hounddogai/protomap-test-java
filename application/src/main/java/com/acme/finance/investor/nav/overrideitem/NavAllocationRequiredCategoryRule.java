package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record NavAllocationRequiredCategoryRule(String message) implements NavAllocationRule {
    @Override
    public List<String> check(NavAllocation item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
