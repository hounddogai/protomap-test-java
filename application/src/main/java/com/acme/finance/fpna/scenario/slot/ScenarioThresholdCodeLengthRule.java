package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public record ScenarioThresholdCodeLengthRule(int maxLength) implements ScenarioThresholdRule {
    @Override
    public List<String> check(ScenarioThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
