package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationAssignmentRequiredLabelRule(String message) implements AllocationAssignmentRule {
    @Override
    public List<String> check(AllocationAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
