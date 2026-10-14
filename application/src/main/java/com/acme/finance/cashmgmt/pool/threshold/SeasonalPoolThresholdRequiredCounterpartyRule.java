package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPoolThresholdRequiredCounterpartyRule(String message) implements SeasonalPoolThresholdRule {
    @Override
    public List<String> check(SeasonalPoolThreshold item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
