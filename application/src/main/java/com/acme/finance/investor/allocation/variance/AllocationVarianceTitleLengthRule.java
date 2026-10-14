package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceTitleLengthRule(int maxLength) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
