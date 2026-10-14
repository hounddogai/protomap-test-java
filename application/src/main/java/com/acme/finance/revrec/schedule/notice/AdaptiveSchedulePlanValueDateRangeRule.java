package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePlanValueDateRangeRule(int min, int max) implements AdaptiveSchedulePlanRule {
    @Override
    public List<String> check(AdaptiveSchedulePlan item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
