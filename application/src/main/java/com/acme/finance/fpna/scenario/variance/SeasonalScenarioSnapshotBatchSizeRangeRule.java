package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScenarioSnapshotBatchSizeRangeRule(int min, int max) implements SeasonalScenarioSnapshotRule {
    @Override
    public List<String> check(SeasonalScenarioSnapshot item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
