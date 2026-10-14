package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record EliminationAssignmentRequiredTitleRule(String message) implements EliminationAssignmentRule {
    @Override
    public List<String> check(EliminationAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
