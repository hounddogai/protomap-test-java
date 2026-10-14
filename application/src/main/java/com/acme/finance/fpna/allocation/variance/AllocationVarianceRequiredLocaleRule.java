package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceRequiredLocaleRule(String message) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
