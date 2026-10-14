package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record ScenarioMetricTitleLengthRule(int maxLength) implements ScenarioMetricRule {
    @Override
    public List<String> check(ScenarioMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
