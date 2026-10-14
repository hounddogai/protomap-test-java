package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionTierRequiredLabelRule(String message) implements PlanVersionTierRule {
    @Override
    public List<String> check(PlanVersionTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
