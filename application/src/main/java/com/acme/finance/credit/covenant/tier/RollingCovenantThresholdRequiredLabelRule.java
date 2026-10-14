package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantThresholdRequiredLabelRule(String message) implements RollingCovenantThresholdRule {
    @Override
    public List<String> check(RollingCovenantThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
