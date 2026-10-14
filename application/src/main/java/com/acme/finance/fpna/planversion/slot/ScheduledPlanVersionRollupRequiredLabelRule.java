package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPlanVersionRollupRequiredLabelRule(String message) implements ScheduledPlanVersionRollupRule {
    @Override
    public List<String> check(ScheduledPlanVersionRollup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
