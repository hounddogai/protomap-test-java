package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBatchCapacityRangeRule(int min, int max) implements ScenarioBatchRule {
    @Override
    public List<String> check(ScenarioBatch item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
