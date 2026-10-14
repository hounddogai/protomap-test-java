package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScenarioScheduleCodeLengthRule(int maxLength) implements AdaptiveScenarioScheduleRule {
    @Override
    public List<String> check(AdaptiveScenarioSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
