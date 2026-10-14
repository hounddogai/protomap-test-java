package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceRequiredContactEmailRule(String message) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
