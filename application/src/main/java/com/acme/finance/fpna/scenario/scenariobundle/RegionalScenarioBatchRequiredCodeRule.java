package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioBatchRequiredCodeRule(String message) implements RegionalScenarioBatchRule {
    @Override
    public List<String> check(RegionalScenarioBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
