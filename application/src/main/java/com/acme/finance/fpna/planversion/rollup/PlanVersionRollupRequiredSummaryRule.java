package com.acme.finance.fpna.planversion.rollup;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionRollupRequiredSummaryRule(String message) implements PlanVersionRollupRule {
    @Override
    public List<String> check(PlanVersionRollup item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
