package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPoolThresholdRequiredCodeRule(String message) implements SeasonalPoolThresholdRule {
    @Override
    public List<String> check(SeasonalPoolThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
