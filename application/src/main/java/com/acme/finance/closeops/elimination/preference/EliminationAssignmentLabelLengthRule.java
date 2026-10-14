package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record EliminationAssignmentLabelLengthRule(int maxLength) implements EliminationAssignmentRule {
    @Override
    public List<String> check(EliminationAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
