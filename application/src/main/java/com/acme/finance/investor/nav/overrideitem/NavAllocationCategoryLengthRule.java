package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record NavAllocationCategoryLengthRule(int maxLength) implements NavAllocationRule {
    @Override
    public List<String> check(NavAllocation item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
