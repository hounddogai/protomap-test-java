package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationMilestoneRequiredLabelRule(String message) implements ConsolidationMilestoneRule {
    @Override
    public List<String> check(ConsolidationMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
