package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalScenarioRollupRequiredUnitRule(String message) implements GlobalScenarioRollupRule {
    @Override
    public List<String> check(GlobalScenarioRollup item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
