package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionProfileRequiredCodeRule(String message) implements PlanVersionProfileRule {
    @Override
    public List<String> check(PlanVersionProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
