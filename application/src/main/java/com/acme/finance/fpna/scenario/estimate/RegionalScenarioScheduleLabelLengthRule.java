package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioScheduleLabelLengthRule(int maxLength) implements RegionalScenarioScheduleRule {
    @Override
    public List<String> check(RegionalScenarioSchedule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
