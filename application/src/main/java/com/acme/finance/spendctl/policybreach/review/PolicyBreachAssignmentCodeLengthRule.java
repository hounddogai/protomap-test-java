package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAssignmentCodeLengthRule(int maxLength) implements PolicyBreachAssignmentRule {
    @Override
    public List<String> check(PolicyBreachAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
