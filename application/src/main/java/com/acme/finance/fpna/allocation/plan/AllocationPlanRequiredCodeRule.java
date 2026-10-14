package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public record AllocationPlanRequiredCodeRule(String message) implements AllocationPlanRule {
    @Override
    public List<String> check(AllocationPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
