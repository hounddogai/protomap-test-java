package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public record FilingMilestonePrincipalRangeRule(double min, double max) implements FilingMilestoneRule {
    @Override
    public List<String> check(FilingMilestone item) {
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
