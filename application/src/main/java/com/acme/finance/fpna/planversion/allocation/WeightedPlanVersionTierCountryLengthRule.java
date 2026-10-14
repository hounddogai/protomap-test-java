package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedPlanVersionTierCountryLengthRule(int maxLength) implements WeightedPlanVersionTierRule {
    @Override
    public List<String> check(WeightedPlanVersionTier item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
