package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMetricRequiredRegionRule(String message) implements PlanVersionMetricRule {
    @Override
    public List<String> check(PlanVersionMetric item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
