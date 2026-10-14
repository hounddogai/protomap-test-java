package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record ScenarioMetricActiveGuardRule(int limit) implements ScenarioMetricRule {
    @Override
    public List<String> check(ScenarioMetric item) {
        if (item.isActive() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while active", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
