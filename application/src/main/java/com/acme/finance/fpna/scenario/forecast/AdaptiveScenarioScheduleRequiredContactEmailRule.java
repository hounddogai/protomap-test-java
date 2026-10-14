package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScenarioScheduleRequiredContactEmailRule(String message) implements AdaptiveScenarioScheduleRule {
    @Override
    public List<String> check(AdaptiveScenarioSchedule item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
