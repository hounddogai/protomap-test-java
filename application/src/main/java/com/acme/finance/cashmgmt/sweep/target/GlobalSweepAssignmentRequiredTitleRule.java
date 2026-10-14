package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepAssignmentRequiredTitleRule(String message) implements GlobalSweepAssignmentRule {
    @Override
    public List<String> check(GlobalSweepAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
