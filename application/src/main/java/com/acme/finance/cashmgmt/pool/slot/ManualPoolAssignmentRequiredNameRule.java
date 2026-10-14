package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record ManualPoolAssignmentRequiredNameRule(String message) implements ManualPoolAssignmentRule {
    @Override
    public List<String> check(ManualPoolAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
