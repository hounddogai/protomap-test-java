package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record ScenarioMetricOwnerIdLengthRule(int maxLength) implements ScenarioMetricRule {
    @Override
    public List<String> check(ScenarioMetric item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
