package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;

public record AccrualAssignmentRequiredNameRule(String message) implements AccrualAssignmentRule {
    @Override
    public List<String> check(AccrualAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
