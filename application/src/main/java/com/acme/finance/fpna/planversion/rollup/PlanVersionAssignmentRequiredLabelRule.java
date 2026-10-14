package com.acme.finance.fpna.planversion.rollup;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAssignmentRequiredLabelRule(String message) implements PlanVersionAssignmentRule {
    @Override
    public List<String> check(PlanVersionAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
