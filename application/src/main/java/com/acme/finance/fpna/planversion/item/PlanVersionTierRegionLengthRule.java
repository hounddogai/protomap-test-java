package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionTierRegionLengthRule(int maxLength) implements PlanVersionTierRule {
    @Override
    public List<String> check(PlanVersionTier item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
