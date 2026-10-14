package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationMilestoneRequiredCodeRule(String message) implements AllocationMilestoneRule {
    @Override
    public List<String> check(AllocationMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
