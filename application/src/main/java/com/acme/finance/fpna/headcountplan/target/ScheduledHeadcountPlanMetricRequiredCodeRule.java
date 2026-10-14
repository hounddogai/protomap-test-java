package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanMetricRequiredCodeRule(String message) implements ScheduledHeadcountPlanMetricRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
