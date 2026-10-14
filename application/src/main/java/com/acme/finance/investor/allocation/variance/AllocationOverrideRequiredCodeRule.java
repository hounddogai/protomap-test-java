package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationOverrideRequiredCodeRule(String message) implements AllocationOverrideRule {
    @Override
    public List<String> check(AllocationOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
