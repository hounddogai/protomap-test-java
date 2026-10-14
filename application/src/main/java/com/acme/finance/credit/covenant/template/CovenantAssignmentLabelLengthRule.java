package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record CovenantAssignmentLabelLengthRule(int maxLength) implements CovenantAssignmentRule {
    @Override
    public List<String> check(CovenantAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
