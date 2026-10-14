package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioScheduleNotesLengthRule(int maxLength) implements ScenarioScheduleRule {
    @Override
    public List<String> check(ScenarioSchedule item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
