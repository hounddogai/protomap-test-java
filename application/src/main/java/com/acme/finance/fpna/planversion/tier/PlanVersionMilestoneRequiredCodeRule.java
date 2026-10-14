package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMilestoneRequiredCodeRule(String message) implements PlanVersionMilestoneRule {
    @Override
    public List<String> check(PlanVersionMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
