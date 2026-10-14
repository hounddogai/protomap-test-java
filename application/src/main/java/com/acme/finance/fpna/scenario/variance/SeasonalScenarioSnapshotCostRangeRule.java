package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScenarioSnapshotCostRangeRule(double min, double max) implements SeasonalScenarioSnapshotRule {
    @Override
    public List<String> check(SeasonalScenarioSnapshot item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
