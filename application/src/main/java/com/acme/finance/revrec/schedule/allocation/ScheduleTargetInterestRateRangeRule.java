package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleTargetInterestRateRangeRule(double min, double max) implements ScheduleTargetRule {
    @Override
    public List<String> check(ScheduleTarget item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
