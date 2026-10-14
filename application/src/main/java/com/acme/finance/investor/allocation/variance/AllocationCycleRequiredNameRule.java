package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationCycleRequiredNameRule(String message) implements AllocationCycleRule {
    @Override
    public List<String> check(AllocationCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
