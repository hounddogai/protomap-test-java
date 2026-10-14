package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationAssignmentRequiredChecksumRule(
        String message) implements FallbackAllocationAssignmentRule {
    @Override
    public List<String> check(FallbackAllocationAssignment item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
