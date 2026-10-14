package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioScheduleTenorDaysRangeRule(int min, int max) implements DefaultScenarioScheduleRule {
    @Override
    public List<String> check(DefaultScenarioSchedule item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
