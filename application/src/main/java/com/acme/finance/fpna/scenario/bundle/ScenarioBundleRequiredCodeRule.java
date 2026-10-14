package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBundleRequiredCodeRule(String message) implements ScenarioBundleRule {
    @Override
    public List<String> check(ScenarioBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
