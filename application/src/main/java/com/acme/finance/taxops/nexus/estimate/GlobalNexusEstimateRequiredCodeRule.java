package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusEstimateRequiredCodeRule(String message) implements GlobalNexusEstimateRule {
    @Override
    public List<String> check(GlobalNexusEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
