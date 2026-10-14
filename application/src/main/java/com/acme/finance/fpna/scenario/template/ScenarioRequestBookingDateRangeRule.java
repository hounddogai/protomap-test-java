package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioRequestBookingDateRangeRule(int min, int max) implements ScenarioRequestRule {
    @Override
    public List<String> check(ScenarioRequest item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
