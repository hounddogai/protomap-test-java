package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationEstimateRequiredNameRule(String message) implements AllocationEstimateRule {
    @Override
    public List<String> check(AllocationEstimate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
