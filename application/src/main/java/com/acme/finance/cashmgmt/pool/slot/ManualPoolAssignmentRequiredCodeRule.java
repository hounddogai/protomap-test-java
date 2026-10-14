package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record ManualPoolAssignmentRequiredCodeRule(String message) implements ManualPoolAssignmentRule {
    @Override
    public List<String> check(ManualPoolAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
