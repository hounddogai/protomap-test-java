package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record ScenarioOverrideCodeLengthRule(int maxLength) implements ScenarioOverrideRule {
    @Override
    public List<String> check(ScenarioOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
