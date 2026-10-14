package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public record AllocationBundleDescriptionLengthRule(int maxLength) implements AllocationBundleRule {
    @Override
    public List<String> check(AllocationBundle item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
