package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedScenarioOverrideCodeLengthRule(int maxLength) implements BatchedScenarioOverrideRule {
    @Override
    public List<String> check(BatchedScenarioOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
