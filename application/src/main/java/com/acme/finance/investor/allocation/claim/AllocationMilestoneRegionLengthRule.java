package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationMilestoneRegionLengthRule(int maxLength) implements AllocationMilestoneRule {
    @Override
    public List<String> check(AllocationMilestone item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
