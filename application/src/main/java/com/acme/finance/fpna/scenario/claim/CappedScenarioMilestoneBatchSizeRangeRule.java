package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioMilestoneBatchSizeRangeRule(int min, int max) implements CappedScenarioMilestoneRule {
    @Override
    public List<String> check(CappedScenarioMilestone item) {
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
