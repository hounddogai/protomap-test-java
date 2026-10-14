package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionBaselineRequiredCodeRule(String message) implements PlanVersionBaselineRule {
    @Override
    public List<String> check(PlanVersionBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
