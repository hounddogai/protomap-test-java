package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public record EliminationEstimateNameLengthRule(int maxLength) implements EliminationEstimateRule {
    @Override
    public List<String> check(EliminationEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
