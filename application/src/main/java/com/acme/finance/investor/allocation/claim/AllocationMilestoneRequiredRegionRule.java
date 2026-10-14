package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationMilestoneRequiredRegionRule(String message) implements AllocationMilestoneRule {
    @Override
    public List<String> check(AllocationMilestone item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
