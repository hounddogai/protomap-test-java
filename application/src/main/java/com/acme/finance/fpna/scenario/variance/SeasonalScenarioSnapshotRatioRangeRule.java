package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScenarioSnapshotRatioRangeRule(double min, double max) implements SeasonalScenarioSnapshotRule {
    @Override
    public List<String> check(SeasonalScenarioSnapshot item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
