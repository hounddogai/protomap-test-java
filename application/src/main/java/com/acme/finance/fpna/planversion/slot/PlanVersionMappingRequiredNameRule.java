package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMappingRequiredNameRule(String message) implements PlanVersionMappingRule {
    @Override
    public List<String> check(PlanVersionMapping item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
