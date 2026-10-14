package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationPreferenceCategoryLengthRule(int maxLength) implements AllocationPreferenceRule {
    @Override
    public List<String> check(AllocationPreference item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
