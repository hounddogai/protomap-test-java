package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record ScenarioMetricCodeLengthRule(int maxLength) implements ScenarioMetricRule {
    @Override
    public List<String> check(ScenarioMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
