package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalScenarioRollupUnitLengthRule(int maxLength) implements GlobalScenarioRollupRule {
    @Override
    public List<String> check(GlobalScenarioRollup item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
