package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantMilestoneRequiredNameRule(String message) implements TieredCovenantMilestoneRule {
    @Override
    public List<String> check(TieredCovenantMilestone item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
