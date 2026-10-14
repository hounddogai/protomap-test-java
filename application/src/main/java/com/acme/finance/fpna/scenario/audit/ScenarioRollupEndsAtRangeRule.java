package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record ScenarioRollupEndsAtRangeRule(int min, int max) implements ScenarioRollupRule {
    @Override
    public List<String> check(ScenarioRollup item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
