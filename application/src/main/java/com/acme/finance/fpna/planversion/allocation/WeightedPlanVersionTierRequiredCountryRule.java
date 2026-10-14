package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedPlanVersionTierRequiredCountryRule(String message) implements WeightedPlanVersionTierRule {
    @Override
    public List<String> check(WeightedPlanVersionTier item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
