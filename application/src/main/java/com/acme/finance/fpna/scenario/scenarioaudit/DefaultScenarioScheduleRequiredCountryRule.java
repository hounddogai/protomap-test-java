package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioScheduleRequiredCountryRule(String message) implements DefaultScenarioScheduleRule {
    @Override
    public List<String> check(DefaultScenarioSchedule item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
