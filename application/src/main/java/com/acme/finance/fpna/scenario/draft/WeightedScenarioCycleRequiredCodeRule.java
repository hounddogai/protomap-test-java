package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record WeightedScenarioCycleRequiredCodeRule(String message) implements WeightedScenarioCycleRule {
    @Override
    public List<String> check(WeightedScenarioCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
