package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceRequiredTitleRule(String message) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
