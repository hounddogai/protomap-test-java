package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public record AllocationMilestoneTimezoneLengthRule(int maxLength) implements AllocationMilestoneRule {
    @Override
    public List<String> check(AllocationMilestone item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
