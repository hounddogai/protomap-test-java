package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record LegacyScenarioScheduleRequiredPhoneRule(String message) implements LegacyScenarioScheduleRule {
    @Override
    public List<String> check(LegacyScenarioSchedule item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
