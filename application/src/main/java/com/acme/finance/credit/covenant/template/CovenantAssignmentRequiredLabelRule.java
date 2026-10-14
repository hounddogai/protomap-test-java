package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record CovenantAssignmentRequiredLabelRule(String message) implements CovenantAssignmentRule {
    @Override
    public List<String> check(CovenantAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
