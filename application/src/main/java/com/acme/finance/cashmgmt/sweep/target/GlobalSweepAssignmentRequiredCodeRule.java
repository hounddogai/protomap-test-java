package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepAssignmentRequiredCodeRule(String message) implements GlobalSweepAssignmentRule {
    @Override
    public List<String> check(GlobalSweepAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
