package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioScheduleRequiredCategoryRule(String message) implements ScenarioScheduleRule {
    @Override
    public List<String> check(ScenarioSchedule item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
