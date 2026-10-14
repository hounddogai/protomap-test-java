package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultScheduleMilestoneScoreRangeRule(double min, double max) implements DefaultScheduleMilestoneRule {
    @Override
    public List<String> check(DefaultScheduleMilestone item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
