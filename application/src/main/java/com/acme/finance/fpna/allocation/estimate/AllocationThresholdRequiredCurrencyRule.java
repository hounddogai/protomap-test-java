package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationThresholdRequiredCurrencyRule(String message) implements AllocationThresholdRule {
    @Override
    public List<String> check(AllocationThreshold item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
