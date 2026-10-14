package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachAssignmentRequiredChecksumRule(
        String message) implements LenientPolicyBreachAssignmentRule {
    @Override
    public List<String> check(LenientPolicyBreachAssignment item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
