package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPlanVersionRequestRequiredCodeRule(String message) implements ScheduledPlanVersionRequestRule {
    @Override
    public List<String> check(ScheduledPlanVersionRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
