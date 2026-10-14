package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavThresholdRequiredNameRule(String message) implements WeightedNavThresholdRule {
    @Override
    public List<String> check(WeightedNavThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
