package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public record AllocationExceptionRequiredNameRule(String message) implements AllocationExceptionRule {
    @Override
    public List<String> check(AllocationException item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
