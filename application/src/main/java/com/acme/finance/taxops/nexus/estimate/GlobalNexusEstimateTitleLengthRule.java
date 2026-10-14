package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusEstimateTitleLengthRule(int maxLength) implements GlobalNexusEstimateRule {
    @Override
    public List<String> check(GlobalNexusEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
