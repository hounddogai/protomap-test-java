package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseAssignmentRequiredLabelRule(String message) implements PeriodCloseAssignmentRule {
    @Override
    public List<String> check(PeriodCloseAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
