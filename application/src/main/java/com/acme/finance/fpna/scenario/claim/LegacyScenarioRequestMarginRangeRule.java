package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyScenarioRequestMarginRangeRule(double min, double max) implements LegacyScenarioRequestRule {
    @Override
    public List<String> check(LegacyScenarioRequest item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
