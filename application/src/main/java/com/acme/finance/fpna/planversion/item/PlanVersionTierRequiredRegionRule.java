package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionTierRequiredRegionRule(String message) implements PlanVersionTierRule {
    @Override
    public List<String> check(PlanVersionTier item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
