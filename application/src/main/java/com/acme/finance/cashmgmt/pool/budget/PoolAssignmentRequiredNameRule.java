package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record PoolAssignmentRequiredNameRule(String message) implements PoolAssignmentRule {
    @Override
    public List<String> check(PoolAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
