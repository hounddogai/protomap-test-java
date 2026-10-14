package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusEstimateRegionLengthRule(int maxLength) implements GlobalNexusEstimateRule {
    @Override
    public List<String> check(GlobalNexusEstimate item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
