package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationAssignmentTimezoneLengthRule(
        int maxLength) implements FallbackAllocationAssignmentRule {
    @Override
    public List<String> check(FallbackAllocationAssignment item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
