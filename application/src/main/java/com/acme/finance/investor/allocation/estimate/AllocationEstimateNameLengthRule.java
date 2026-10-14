package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationEstimateNameLengthRule(int maxLength) implements AllocationEstimateRule {
    @Override
    public List<String> check(AllocationEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
