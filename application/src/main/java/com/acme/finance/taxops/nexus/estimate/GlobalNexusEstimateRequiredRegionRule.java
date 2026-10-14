package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusEstimateRequiredRegionRule(String message) implements GlobalNexusEstimateRule {
    @Override
    public List<String> check(GlobalNexusEstimate item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
