package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualAssignmentRequiredGlAccountRule(String message) implements GlobalAccrualAssignmentRule {
    @Override
    public List<String> check(GlobalAccrualAssignment item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
