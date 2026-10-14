package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAssignmentCostRangeRule(double min, double max) implements ScenarioAssignmentRule {
    @Override
    public List<String> check(ScenarioAssignment item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
