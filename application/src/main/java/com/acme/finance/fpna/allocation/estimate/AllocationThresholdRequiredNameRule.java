package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationThresholdRequiredNameRule(String message) implements AllocationThresholdRule {
    @Override
    public List<String> check(AllocationThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
