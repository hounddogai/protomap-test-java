package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record RegionalScheduleItemCostRangeRule(double min, double max) implements RegionalScheduleItemRule {
    @Override
    public List<String> check(RegionalScheduleItem item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
