package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public record AllocationAssignmentRequiredDescriptionRule(String message) implements AllocationAssignmentRule {
    @Override
    public List<String> check(AllocationAssignment item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
