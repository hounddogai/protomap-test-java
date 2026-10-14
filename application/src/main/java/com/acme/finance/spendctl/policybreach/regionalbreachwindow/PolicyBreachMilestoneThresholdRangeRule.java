package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachMilestoneThresholdRangeRule(double min, double max) implements PolicyBreachMilestoneRule {
    @Override
    public List<String> check(PolicyBreachMilestone item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
