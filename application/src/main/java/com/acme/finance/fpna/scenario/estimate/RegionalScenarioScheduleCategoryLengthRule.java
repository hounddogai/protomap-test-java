package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioScheduleCategoryLengthRule(int maxLength) implements RegionalScenarioScheduleRule {
    @Override
    public List<String> check(RegionalScenarioSchedule item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
