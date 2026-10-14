package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionVarianceRequiredCategoryRule(String message) implements PlanVersionVarianceRule {
    @Override
    public List<String> check(PlanVersionVariance item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
