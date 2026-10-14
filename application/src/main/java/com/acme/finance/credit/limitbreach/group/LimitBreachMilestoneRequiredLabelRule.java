package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachMilestoneRequiredLabelRule(String message) implements LimitBreachMilestoneRule {
    @Override
    public List<String> check(LimitBreachMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
