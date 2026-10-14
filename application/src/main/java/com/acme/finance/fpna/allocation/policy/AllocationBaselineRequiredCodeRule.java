package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record AllocationBaselineRequiredCodeRule(String message) implements AllocationBaselineRule {
    @Override
    public List<String> check(AllocationBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
