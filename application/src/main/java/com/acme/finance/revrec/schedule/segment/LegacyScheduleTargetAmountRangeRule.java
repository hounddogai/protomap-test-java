package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleTargetAmountRangeRule(double min, double max) implements LegacyScheduleTargetRule {
    @Override
    public List<String> check(LegacyScheduleTarget item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
