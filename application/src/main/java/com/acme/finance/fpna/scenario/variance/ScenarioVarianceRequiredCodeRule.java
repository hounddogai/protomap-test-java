package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record ScenarioVarianceRequiredCodeRule(String message) implements ScenarioVarianceRule {
    @Override
    public List<String> check(ScenarioVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
