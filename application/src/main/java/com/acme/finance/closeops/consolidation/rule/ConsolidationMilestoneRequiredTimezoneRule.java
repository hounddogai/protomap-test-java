package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationMilestoneRequiredTimezoneRule(String message) implements ConsolidationMilestoneRule {
    @Override
    public List<String> check(ConsolidationMilestone item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
