package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePlanPrincipalRangeRule(double min, double max) implements AdaptiveSchedulePlanRule {
    @Override
    public List<String> check(AdaptiveSchedulePlan item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
