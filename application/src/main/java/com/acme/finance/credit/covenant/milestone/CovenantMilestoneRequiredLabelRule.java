package com.acme.finance.credit.covenant.milestone;

import java.util.ArrayList;
import java.util.List;

public record CovenantMilestoneRequiredLabelRule(String message) implements CovenantMilestoneRule {
    @Override
    public List<String> check(CovenantMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
