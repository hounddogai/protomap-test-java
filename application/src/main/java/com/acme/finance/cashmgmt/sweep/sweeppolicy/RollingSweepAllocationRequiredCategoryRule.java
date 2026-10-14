package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record RollingSweepAllocationRequiredCategoryRule(String message) implements RollingSweepAllocationRule {
    @Override
    public List<String> check(RollingSweepAllocation item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
