package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionOverrideRequiredCodeRule(String message) implements PlanVersionOverrideRule {
    @Override
    public List<String> check(PlanVersionOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
