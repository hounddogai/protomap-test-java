package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachAssignmentCodeLengthRule(int maxLength) implements LenientPolicyBreachAssignmentRule {
    @Override
    public List<String> check(LenientPolicyBreachAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
