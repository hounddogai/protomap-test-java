package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public record EliminationThresholdRequiredNameRule(String message) implements EliminationThresholdRule {
    @Override
    public List<String> check(EliminationThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
