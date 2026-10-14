package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusEstimateNameLengthRule(int maxLength) implements GlobalNexusEstimateRule {
    @Override
    public List<String> check(GlobalNexusEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
